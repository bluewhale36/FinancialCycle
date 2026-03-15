package com.bluewhale.financialcycle.main.dto;

import com.bluewhale.financialcycle.financial.common.dto.BudgetPlannerDTO;

import java.time.LocalDate;

public record DashboardDTO(
        BudgetPlannerDTO planner,// 핵심 캘린더 데이터
        String memberName,// 사용자 이름
        int emptyCells,// 캘린더 시작 요일 맞춤용 빈칸 수
        LocalDate prevCycleDate,// 이전 주기 기준일
        LocalDate nextCycleDate// 다음 주기 기준일
) {}