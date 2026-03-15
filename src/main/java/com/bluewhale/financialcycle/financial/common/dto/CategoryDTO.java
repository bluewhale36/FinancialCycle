package com.bluewhale.financialcycle.financial.common.dto;

import com.bluewhale.financialcycle.financial.common.domain.entity.Category;
import com.bluewhale.financialcycle.financial.common.enums.TransactionType;

public record CategoryDTO(
        Long id,
        String name,
        TransactionType transactionType
) {
    public static CategoryDTO fromEntity(Category category) {
        return new CategoryDTO(
                category.getId(),
                category.getName(),
                category.getTransactionType()
        );
    }
}
