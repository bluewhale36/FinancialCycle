package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.AbstractPatternDetail;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.SpecificDatesDetail;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class SpecificDatesProvider extends AbstractExpectedPatternProvider {


    protected SpecificDatesProvider() {
        super(PatternType.SPECIFIC_DATES);
    }

    @Override
    protected boolean doEvaluate(LocalDate startDate, LocalDate targetDate, AbstractPatternDetail detail) {
        SpecificDatesDetail specificDatesDetail = (SpecificDatesDetail) detail;
        int targetDayOfMonth = targetDate.getDayOfMonth();

        return specificDatesDetail.getSpecificDateSets().stream()
                .flatMap(set -> set.dates().stream())
                .anyMatch(date -> date == targetDayOfMonth);
    }
}
