package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import org.springframework.stereotype.Component;

@Component
public class SpecificDatesProvider extends AbstractExpectedPatternProvider {


    protected SpecificDatesProvider() {
        super(PatternType.SPECIFIC_DATES);
    }

    @Override
    protected void doEvaluate() {

    }
}
