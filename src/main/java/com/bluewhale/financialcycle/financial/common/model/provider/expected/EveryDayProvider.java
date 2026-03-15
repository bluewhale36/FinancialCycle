package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import org.springframework.stereotype.Component;

@Component
public class EveryDayProvider extends AbstractExpectedPatternProvider {


    protected EveryDayProvider() {
        super(PatternType.EVERY_DAY);
    }

    @Override
    protected void doEvaluate() {

    }
}
