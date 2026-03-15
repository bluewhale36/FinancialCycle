package com.bluewhale.financialcycle.financial.common.model.manager;

import com.bluewhale.financialcycle.financial.actual.domain.entity.ActualRecord;
import com.bluewhale.financialcycle.financial.common.dto.BudgetPlannerDTO;
import com.bluewhale.financialcycle.financial.common.dto.CalendarDayDTO;
import com.bluewhale.financialcycle.financial.common.dto.DailyItemDTO;
import com.bluewhale.financialcycle.financial.common.enums.TransactionType;
import com.bluewhale.financialcycle.financial.common.model.provider.actual.ActualRecordProvider;
import com.bluewhale.financialcycle.financial.common.model.provider.expected.ExpectedPatternProvider;
import com.bluewhale.financialcycle.financial.expected.domain.entity.ExpectedPattern;
import com.bluewhale.financialcycle.financial.expected.repository.ExpectedPatternRepository;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class BudgetPlannerManager {

    private final ActualRecordProvider actualRecordProvider;
    private final ExpectedPatternRepository expectedPatternRepository;

    // 전략 패턴: 구현된 모든 ExpectedPatternProvider 들을 리스트로 자동 주입받음
    private final List<ExpectedPatternProvider> expectedPatternProviders;

    public BudgetPlannerDTO generatePlanner(Member member, LocalDate targetDate) {

        // 1. 주기 범위 계산 (시작일 ~ 종료일)
        LocalDate cycleStart = calculateCycleStartDate(targetDate, member.getCycleStartDay());
        LocalDate cycleEnd = cycleStart.plusMonths(1).minusDays(1);

        // 2. DB 데이터 일괄 조회 (N+1 방지 및 성능 최적화)
        List<ExpectedPattern> expectedPatterns = expectedPatternRepository.findAllByMemberAndIsEnabledIsTrue(member);
        Map<LocalDate, List<ActualRecord>> actualRecordsByDate = actualRecordProvider.getRecordsGroupedByDate(member, cycleStart, cycleEnd);

        // 3. 집계용 변수 초기화
        long totalExpectedIncome = 0;
        long totalExpectedExpense = 0;
        long totalActualIncome = 0;
        long totalActualExpense = 0;
        List<CalendarDayDTO> calendarDays = new ArrayList<>();

        LocalDate current = cycleStart;
        LocalDate today = LocalDate.now();

        // 4. 주기 내 일자별 반복 검사 (캘린더 조립)
        while (!current.isAfter(cycleEnd)) {
            List<DailyItemDTO> dailyExpectedItems = new ArrayList<>();
            List<DailyItemDTO> dailyActualItems = new ArrayList<>();

            long dailyExpIncome = 0, dailyExpExpense = 0;
            long dailyActIncome = 0, dailyActExpense = 0;

            // --- A. 해당 일자의 실제 내역(Actual) 처리 ---
            List<ActualRecord> dayActuals = actualRecordsByDate.getOrDefault(current, List.of());
            for (ActualRecord actual : dayActuals) {
                dailyActualItems.add(DailyItemDTO.fromActual(actual));
                if (actual.getTransactionType() == TransactionType.INCOME) {
                    dailyActIncome += actual.getActualAmount();
                } else {
                    dailyActExpense += actual.getActualAmount();
                }
            }

            // --- B. 해당 일자의 예상 패턴(Expected) 검사 및 처리 ---
            for (ExpectedPattern pattern : expectedPatterns) {
                // 다형성을 통해 해당 날짜에 패턴이 일어나는지 평가
                if (isPatternOccurring(pattern, current)) {

                    // 핵심 로직: 이 패턴과 연관된 '실제 지출'이 오늘 발생했는지 검사 (승계/확정 여부)
                    boolean isCompleted = dayActuals.stream()
                            .anyMatch(actual -> actual.getExpectedPattern() != null &&
                                    actual.getExpectedPattern().getId().equals(pattern.getId()));

                    dailyExpectedItems.add(DailyItemDTO.fromExpected(pattern, isCompleted));

                    if (pattern.getTransactionType() == TransactionType.INCOME) {
                        dailyExpIncome += pattern.getExpectedAmount();
                    } else {
                        dailyExpExpense += pattern.getExpectedAmount();
                    }
                }
            }

            // --- C. 일별 DTO 생성 ---
            calendarDays.add(new CalendarDayDTO(
                    current, current.isEqual(today),
                    dailyExpIncome, dailyExpExpense,
                    dailyActIncome, dailyActExpense,
                    dailyExpectedItems, dailyActualItems
            ));

            // 총합 누적
            totalExpectedIncome += dailyExpIncome;
            totalExpectedExpense += dailyExpExpense;
            totalActualIncome += dailyActIncome;
            totalActualExpense += dailyActExpense;

            current = current.plusDays(1); // 다음 날짜로 이동
        }

        // 5. 최종 캘린더 DTO 반환
        return new BudgetPlannerDTO(
                cycleStart, cycleEnd,
                totalExpectedIncome, totalExpectedExpense,
                totalActualIncome, totalActualExpense,
                calendarDays
        );
    }

    // --- 내부 유틸리티 메서드 ---

    private LocalDate calculateCycleStartDate(LocalDate targetDate, int cycleStartDay) {
        if (targetDate.getDayOfMonth() >= cycleStartDay) {
            return targetDate.withDayOfMonth(cycleStartDay);
        } else {
            return targetDate.minusMonths(1).withDayOfMonth(cycleStartDay);
        }
    }

    private boolean isPatternOccurring(ExpectedPattern pattern, LocalDate date) {
        return expectedPatternProviders.stream()
                .filter(provider -> provider.supports(pattern.getPattern().getPatternType()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("지원하지 않는 패턴 타입입니다: " + pattern.getPattern().getPatternType()))
                .evaluate(pattern, date);
    }
}