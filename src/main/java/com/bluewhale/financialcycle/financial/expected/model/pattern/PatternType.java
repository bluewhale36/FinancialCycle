package com.bluewhale.financialcycle.financial.expected.model.pattern;

import com.bluewhale.financialcycle.financial.expected.model.pattern.detail.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PatternType {
    EVERY_DAY("매일", EveryDayDetail.class),
    CYCLICAL("주기적으로", CyclicalDetail.class),
    SPECIFIC_DAYS("특정 요일에", SpecificDaysDetail.class),
    SPECIFIC_DATES("특정 날짜에", SpecificDatesDetail.class),
    INTERVAL("특정 간격으로", IntervalDetail.class);

    private final String title;
    private final Class<? extends AbstractPatternDetail> detailClass;

    public boolean supportsDetailClass(Class<? extends AbstractPatternDetail> type) {
        return detailClass.isAssignableFrom(type);
    }
}
