package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import org.springframework.stereotype.Component;

@Component
public class IntervalProvider extends AbstractExpectedPatternProvider {


    protected IntervalProvider() {
        super(PatternType.INTERVAL);
    }

    @Override
    protected void doEvaluate() {

    }
}
