package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import org.springframework.stereotype.Component;

@Component
public class SpecificDaysProvider extends AbstractExpectedPatternProvider {


    protected SpecificDaysProvider() {
        super(PatternType.SPECIFIC_DAYS);
    }

    @Override
    protected void doEvaluate() {

    }
}
