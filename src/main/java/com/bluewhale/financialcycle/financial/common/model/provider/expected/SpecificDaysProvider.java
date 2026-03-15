package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.AbstractPatternDetail;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.SpecificDaysDetail;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;

@Component
public class SpecificDaysProvider extends AbstractExpectedPatternProvider {


    protected SpecificDaysProvider() {
        super(PatternType.SPECIFIC_DAYS);
    }

    @Override
    protected boolean doEvaluate(LocalDate startDate, LocalDate targetDate, AbstractPatternDetail detail) {
        SpecificDaysDetail specificDaysDetail = (SpecificDaysDetail) detail;
        DayOfWeek targetDayOfWeek = targetDate.getDayOfWeek();

        return specificDaysDetail.getSpecificDaySets().stream()
                .flatMap(set -> set.days().stream())
                .anyMatch(day -> day.getInDayOfWeek() == targetDayOfWeek);
    }
}
