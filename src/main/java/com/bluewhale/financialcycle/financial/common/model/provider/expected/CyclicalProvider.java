package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.AbstractPatternDetail;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.CyclicalDetail;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Component
public class CyclicalProvider extends AbstractExpectedPatternProvider {

    protected CyclicalProvider() {
        super(PatternType.CYCLICAL);
    }

    @Override
    protected boolean doEvaluate(LocalDate startDate, LocalDate targetDate, AbstractPatternDetail detail) {
        CyclicalDetail cyclicalDetail = (CyclicalDetail) detail;

        long diffDays = ChronoUnit.DAYS.between(startDate, targetDate);
        int totalCycleDays = cyclicalDetail.getOnDurationInDays() + cyclicalDetail.getOffDurationInDays();

        long currentCycleDay = diffDays % totalCycleDays;

        // 전체 주기 중에서 OnDuration 구간 내에 있으면 발생한 것으로 간주합니다.
        return currentCycleDay < cyclicalDetail.getOnDurationInDays();
    }
}
