package com.bluewhale.financialcycle.financial.expected.domain.entity;

import com.bluewhale.financialcycle.common.domain.entity.BaseTimeEntity;
import com.bluewhale.financialcycle.financial.common.domain.entity.Category;
import com.bluewhale.financialcycle.financial.common.enums.TransactionType;
import com.bluewhale.financialcycle.financial.expected.model.converter.PatternConverter;
import com.bluewhale.financialcycle.financial.expected.model.pattern.Pattern;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@Getter
@Table(name = "expected_pattern")
public class ExpectedPattern extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type")
    private TransactionType transactionType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "title")
    private String title;

    @Column(name = "expected_amount")
    private long expectedAmount;

    @Column(columnDefinition = "JSON", name="pattern")
    @Convert(converter = PatternConverter.class)
    private Pattern pattern;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "is_enabled")
    private boolean isEnabled;
}
