package com.bluewhale.financialcycle.member.controller;

import com.bluewhale.financialcycle.member.dto.MemberRegisterRequestDTO;
import com.bluewhale.financialcycle.member.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Slf4j
@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/login")
    public String login() {
        return "member/login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("memberRegisterRequest", MemberRegisterRequestDTO.empty());
        return "member/register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("memberRegisterRequest") MemberRegisterRequestDTO registerRequest,
            BindingResult bindingResult
    ) {
        // 회원 가입 처리 로직 (예: 서비스 호출)
        log.info("회원가입 요청: {}", registerRequest);

        if (bindingResult.hasErrors()) {
            log.info("회원가입 유효성 검사 실패: {}", bindingResult);
            return "member/register";
        }

        try {
            memberService.registerMember(registerRequest);
            log.info("회원가입 성공: {}", registerRequest.loginId());
        } catch (Exception e) {
            log.error("회원가입 실패: {}", e.getMessage());
            bindingResult.reject("registrationError", "회원가입 중 오류가 발생했습니다. 다시 시도해주세요.");
            return "member/register";
        }

        return "redirect:/login";
    }
}
