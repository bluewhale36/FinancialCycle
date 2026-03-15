package com.bluewhale.financialcycle.member.controller;

import com.bluewhale.financialcycle.member.domain.entity.Member;
import com.bluewhale.financialcycle.member.dto.MemberUpdateRequestDTO;
import com.bluewhale.financialcycle.member.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/member/settings")
public class MemberSettingsController {

    private final MemberService memberService;

    @GetMapping
    public String settings(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        String loginId = userDetails.getUsername();

        model.addAttribute("updateRequest", memberService.getMemberUpdateRequestByLoginId(loginId));
        model.addAttribute("loginId", loginId); // 화면 표시용

        return "member/settings";
    }

    // POST: 회원 정보 수정 처리
    @PostMapping
    public String processSettingsUpdate(@AuthenticationPrincipal UserDetails userDetails,
                                        @Valid @ModelAttribute("updateRequest") MemberUpdateRequestDTO request,
                                        BindingResult bindingResult,
                                        Model model,
                                        RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("loginId", userDetails.getUsername());
            return "settings";
        }

        try {
            // 서비스 계층으로 수정 로직 위임 (비밀번호가 비어있으면 기존 비번 유지 등의 로직 수행)
            memberService.updateMember(userDetails.getUsername(), request);

            // 성공 메시지를 띄우기 위해 파라미터 전달
            redirectAttributes.addAttribute("success", true);
        } catch (Exception e) {
            bindingResult.reject("updateFail", e.getMessage());
            model.addAttribute("loginId", userDetails.getUsername());
            return "settings";
        }

        return "redirect:/member/settings";
    }
}
