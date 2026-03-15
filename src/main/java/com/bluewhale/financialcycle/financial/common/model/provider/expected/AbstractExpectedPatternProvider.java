package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class AbstractExpectedPatternProvider implements ExpectedPatternProvider {

    private final PatternType supportingPatternType;

    protected AbstractExpectedPatternProvider(PatternType supportingPatternType) {
        this.supportingPatternType = supportingPatternType;
    }

    @Override
    public boolean supports(PatternType type) {
        return supportingPatternType.equals(type);
    }

    @Override
    public void evaluate() {

        // TODO : doEvaluate() method call
    }

    protected abstract void doEvaluate();
}
