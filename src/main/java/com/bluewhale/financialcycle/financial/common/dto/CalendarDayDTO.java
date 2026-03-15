package com.bluewhale.financialcycle.financial.common.dto;

import java.time.LocalDate;
import java.util.List;

public record CalendarDayDTO(
        LocalDate date,
        boolean isToday,
        long dailyExpectedIncome,
        long dailyExpectedExpense,
        long dailyActualIncome,
        long dailyActualExpense,
        List<DailyItemDTO> expectedItems,// 해당 일자에 예정된 패턴들 (예: 월세, 통신비)
        List<DailyItemDTO> actualItems// 해당 일자에 실제로 쓴 내역들
) {}
