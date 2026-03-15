package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.domain.entity.ExpectedPattern;
import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.AbstractPatternDetail;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;

@Slf4j
public abstract class AbstractExpectedPatternProvider implements ExpectedPatternProvider {

    private final PatternType supportingPatternType;

    protected AbstractExpectedPatternProvider(PatternType supportingPatternType) {
        this.supportingPatternType = supportingPatternType;
    }

    @Override
    public boolean supports(PatternType type) {
        return supportingPatternType.equals(type);
    }

    @Override
    public boolean evaluate(ExpectedPattern expectedPattern, LocalDate targetDate) {
        // 공통 로직: 타겟 날짜가 패턴의 시작일 전이거나, 종료일이 있는데 종료일 이후라면 무조건 false
        if (targetDate.isBefore(expectedPattern.getStartDate())) return false;
        if (expectedPattern.getEndDate() != null && targetDate.isAfter(expectedPattern.getEndDate())) return false;

        AbstractPatternDetail detail = expectedPattern.getPattern().getPatternDetail();

        // 하위 클래스의 상세 계산 로직 호출
        return doEvaluate(expectedPattern.getStartDate(), targetDate, detail);
    }

    protected abstract boolean doEvaluate(LocalDate startDate, LocalDate targetDate, AbstractPatternDetail detail);
}
