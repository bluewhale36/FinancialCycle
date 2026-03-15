package com.bluewhale.financialcycle.financial.common.dto;

import java.time.LocalDate;
import java.util.List;

public record BudgetPlannerDTO(
        LocalDate cycleStartDate,
        LocalDate cycleEndDate,
        long totalExpectedIncome,
        long totalExpectedExpense,
        long totalActualIncome,
        long totalActualExpense,
        List<CalendarDayDTO> calendarDays
) {}
