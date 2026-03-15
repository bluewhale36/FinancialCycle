package com.bluewhale.financialcycle.financial.expected.model.pattern;

import com.bluewhale.financialcycle.financial.common.model.provider.expected.*;
import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PatternType {

    EVERY_DAY("매일", EveryDayDetail.class, EveryDayProvider.class),
    CYCLICAL("주기적으로", CyclicalDetail.class, CyclicalProvider.class),
    SPECIFIC_DAYS("특정 요일에", SpecificDaysDetail.class, SpecificDaysProvider.class),
    SPECIFIC_DATES("특정 날짜에", SpecificDatesDetail.class, SpecificDatesProvider.class),
    INTERVAL("특정 간격으로", IntervalDetail.class, IntervalProvider.class);

    private final String title;
    private final Class<? extends AbstractPatternDetail> detailClass;
    private final Class<? extends AbstractExpectedPatternProvider> providerClass;

    public boolean supportsDetailClass(Class<? extends AbstractPatternDetail> type) {
        return detailClass.isAssignableFrom(type);
    }
}
