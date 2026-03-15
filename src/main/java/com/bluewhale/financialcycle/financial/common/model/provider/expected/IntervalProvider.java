package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.AbstractPatternDetail;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.IntervalDetail;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Component
public class IntervalProvider extends AbstractExpectedPatternProvider {


    protected IntervalProvider() {
        super(PatternType.INTERVAL);
    }

    @Override
    protected boolean doEvaluate(LocalDate startDate, LocalDate targetDate, AbstractPatternDetail detail) {
        IntervalDetail intervalDetail = (IntervalDetail) detail;

        // 시작일과 타겟 날짜 간의 일수 차이를 구하여 간격(interval)으로 나누어 떨어지면 해당일입니다.
        long daysBetween = ChronoUnit.DAYS.between(startDate, targetDate);
        return daysBetween % intervalDetail.getInterval() == 0;
    }
}
