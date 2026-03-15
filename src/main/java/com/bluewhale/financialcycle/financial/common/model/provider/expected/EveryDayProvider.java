package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.AbstractPatternDetail;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class EveryDayProvider extends AbstractExpectedPatternProvider {


    protected EveryDayProvider() {
        super(PatternType.EVERY_DAY);
    }

    @Override
    protected boolean doEvaluate(LocalDate startDate, LocalDate targetDate, AbstractPatternDetail detail) {
        return true; // 매일 발생하는 패턴이므로, 타겟 날짜가 시작일 이후라면 무조건 true
    }
}
