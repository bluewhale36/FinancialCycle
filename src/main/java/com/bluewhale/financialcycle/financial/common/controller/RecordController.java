package com.bluewhale.financialcycle.financial.common.controller;

import com.bluewhale.financialcycle.financial.common.service.CategoryService;
import com.bluewhale.financialcycle.member.dto.MemberDTO;
import com.bluewhale.financialcycle.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Slf4j
@Controller
@RequestMapping("/record")
@RequiredArgsConstructor
public class RecordController {

    private final MemberService memberService;
    private final CategoryService categoryService;

    @GetMapping("/new")
    public String showAddRecordForm(
            @AuthenticationPrincipal UserDetails userDetails,
            // 🌟 캘린더에서 넘어오는 날짜 파라미터 수신 (선택적)
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            Model model
    ) {

        // 1. 현재 로그인한 회원 엔티티 조회
        MemberDTO dto = memberService.getMemberDTOByLoginId(userDetails.getUsername());

        // 2. 해당 회원이 사용할 수 있는 카테고리 목록(기본+커스텀)을 모델에 담아 뷰로 전달
        model.addAttribute("categories", categoryService.getAvailableCategories(dto.loginId()));

        // 🌟 전달받은 날짜가 없으면 오늘 날짜로, 있으면 해당 날짜로 세팅하여 모델에 전달
        LocalDate targetDate = (date != null) ? date : LocalDate.now();
        model.addAttribute("selectedDate", targetDate);

        return "financial/record/add";
    }
}