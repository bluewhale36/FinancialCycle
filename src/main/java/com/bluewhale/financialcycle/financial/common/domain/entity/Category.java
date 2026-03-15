package com.bluewhale.financialcycle.financial.common.domain.entity;

import com.bluewhale.financialcycle.common.domain.entity.BaseTimeEntity;
import com.bluewhale.financialcycle.financial.common.enums.TransactionType;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@Getter
@Table(name = "category")
public class Category extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Nullable
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type")
    private TransactionType transactionType;

    @Column(name = "name")
    private String name;

    @Column(name = "is_enabled")
    private boolean isEnabled;

}
