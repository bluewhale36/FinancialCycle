package com.bluewhale.financialcycle.financial.actual.domain.entity;

import com.bluewhale.financialcycle.common.domain.entity.BaseTimeEntity;
import com.bluewhale.financialcycle.financial.common.domain.entity.Category;
import com.bluewhale.financialcycle.financial.common.enums.TransactionType;
import com.bluewhale.financialcycle.financial.expected.domain.entity.ExpectedPattern;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@Getter
@Table(name = "actual_record")
public class ActualRecord extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expected_pattern_id")
    private ExpectedPattern expectedPattern;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type")
    private TransactionType transactionType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "title")
    private String title;

    @Column(name = "actual_amount")
    private Long actualAmount;

    @Column(name = "transaction_date")
    private LocalDate transactionDate;

    @Column(name = "memo")
    private String memo;
}
