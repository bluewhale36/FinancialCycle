package com.bluewhale.financialcycle.financial.common.model.manager;

import com.bluewhale.financialcycle.financial.common.model.provider.actual.ActualRecordProvider;
import com.bluewhale.financialcycle.financial.common.model.provider.expected.ExpectedPatternProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class BudgetPlannerManager {

    private final ActualRecordProvider actualRecordProvider;
    private final List<ExpectedPatternProvider> expectedPatternProvider;
}
