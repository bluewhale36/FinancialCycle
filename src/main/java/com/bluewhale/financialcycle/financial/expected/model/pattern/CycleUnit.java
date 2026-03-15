package com.bluewhale.financialcycle.financial.expected.model.pattern;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.function.IntUnaryOperator;

@Getter
@RequiredArgsConstructor
public enum CycleUnit {

    DAY("일", x -> x),
    WEEK("주",x -> x *7);

    private final String title;
    private final IntUnaryOperator operator;

    public Integer getDurationAsDays(int value) {
        return operator.applyAsInt(value);
    }
}
