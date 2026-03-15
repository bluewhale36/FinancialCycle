package com.bluewhale.financialcycle.financial.common.model.provider.expected;

import com.bluewhale.financialcycle.financial.expected.domain.entity.ExpectedPattern;
import com.bluewhale.financialcycle.financial.expected.model.pattern.PatternType;

import java.time.LocalDate;

public interface ExpectedPatternProvider {

    boolean supports(PatternType type);
    boolean evaluate(ExpectedPattern expectedPattern, LocalDate targetDate);
}
