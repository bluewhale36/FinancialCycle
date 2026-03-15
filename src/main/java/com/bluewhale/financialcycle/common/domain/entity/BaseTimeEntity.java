package com.bluewhale.financialcycle.common.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@MappedSuperclass // 상속받는 엔티티들에게 아래 필드들을 컬럼으로 인식시킴
@EntityListeners(AuditingEntityListener.class) // JPA 에게 해당 엔티티의 시간 값을 자동으로 넣어주도록 위임
public abstract class BaseTimeEntity {

    @CreatedDate
    @Column(updatable = false, name = "created_at")
    private LocalDateTime createdAt; // 엔티티가 생성되어 저장될 때 시간이 자동 저장됨

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt; // 조회한 엔티티의 값을 변경할 때 시간이 자동 저장됨
}