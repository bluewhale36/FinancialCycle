package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import org.springframework.stereotype.Component;

@Component
public class CyclicalProvider extends AbstractExpectedPatternProvider {

    protected CyclicalProvider() {
        super(PatternType.CYCLICAL);
    }

    @Override
    protected void doEvaluate() {

    }
}
