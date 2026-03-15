package com.bluewhale.financialcycle.financial.common.dto;

import com.bluewhale.financialcycle.financial.actual.domain.entity.ActualRecord;
import com.bluewhale.financialcycle.financial.common.enums.TransactionType;
import com.bluewhale.financialcycle.financial.expected.domain.entity.ExpectedPattern;

public record DailyItemDTO(
        Long id,                            // DB 식별자 (ExpectedPattern 의 ID 또는 ActualRecord 의 ID)
        String itemType,                    // "EXPECTED" (예상) 또는 "ACTUAL" (실제) - UI 색상 및 버튼 분기용
        TransactionType transactionType,    // "INCOME" (수입) 또는 "EXPENSE" (지출)
        String categoryName,                // 카테고리명 (예: 식비, 통신비)
        String title,                       // 항목명 (예: 스타벅스, 넷플릭스 구독)
        long amount,                        // 금액
        String memo,                        // 메모 (실제 지출인 경우에만 값이 있을 수 있음)
        boolean isCompleted                 // [핵심] '예상' 항목일 경우: 이미 실제 지출로 승계(확정) 처리되었는지 여부
) {
    public static DailyItemDTO fromExpected(ExpectedPattern pattern, boolean isCompleted) {
        return new DailyItemDTO(
                pattern.getId(),
                "EXPECTED",
                pattern.getTransactionType(),
                pattern.getCategory().getName(), // 카테고리 테이블 조인 결과
                pattern.getTitle(),
                pattern.getExpectedAmount(),
                null, // 예상 내역은 메모가 없음
                isCompleted
        );
    }

    public static DailyItemDTO fromActual(ActualRecord record) {
        return new DailyItemDTO(
                record.getId(),
                "ACTUAL",
                record.getTransactionType(),
                record.getCategory().getName(),
                record.getTitle(),
                record.getActualAmount(),
                record.getMemo(),
                true // 실제 내역은 이미 완료된 상태이므로 true
        );
    }
}
