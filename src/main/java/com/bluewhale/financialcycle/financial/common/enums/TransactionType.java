package com.bluewhale.financialcycle.financial.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.function.LongUnaryOperator;

@RequiredArgsConstructor
@Getter
public enum TransactionType {
    INCOME("수입", x -> x),
    EXPENSE("지출", x -> -x);

    private final String description;
    private final LongUnaryOperator operator;
}
