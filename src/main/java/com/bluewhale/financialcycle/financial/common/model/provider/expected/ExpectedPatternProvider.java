package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;

public interface ExpectedPatternProvider {

    boolean supports(PatternType type);
    void evaluate();
}
