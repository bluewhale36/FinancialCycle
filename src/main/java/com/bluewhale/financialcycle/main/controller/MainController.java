package com.bluewhale.financialcycle.main.controller;

import com.bluewhale.financialcycle.financial.common.dto.BudgetPlannerDTO;
import com.bluewhale.financialcycle.financial.common.model.manager.BudgetPlannerManager;
import com.bluewhale.financialcycle.main.dto.DashboardDTO;
import com.bluewhale.financialcycle.main.service.BudgetPlannerService;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import com.bluewhale.financialcycle.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Slf4j
@Controller
@RequiredArgsConstructor
public class MainController {

    private final BudgetPlannerService budgetPlannerService;

    @GetMapping({"", "/"})
    public String index(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate targetDate,
            Model model
    ) {

        DashboardDTO dashboardDTO = budgetPlannerService.getDashboardInfo(userDetails.getUsername(), targetDate);

        // 이전 index.html 코드의 호환성을 유지하기 위해 모델에 풀어서 담아줍니다.
        model.addAttribute("planner", dashboardDTO.planner());
        model.addAttribute("memberName", dashboardDTO.memberName());
        model.addAttribute("emptyCells", dashboardDTO.emptyCells());
        model.addAttribute("prevCycleDate", dashboardDTO.prevCycleDate());
        model.addAttribute("nextCycleDate", dashboardDTO.nextCycleDate());

        return "index";
    }
}
