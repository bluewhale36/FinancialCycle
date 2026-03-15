package com.bluewhale.financialcycle.financial.common.repository;

import com.bluewhale.financialcycle.financial.common.domain.entity.Category;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // member_id가 null(시스템 기본)이거나, 현재 로그인한 사용자 소유이면서 활성화된 카테고리만 조회
    @Query("SELECT c FROM Category c WHERE (c.member IS NULL OR c.member = :member) AND c.isEnabled = true")
    List<Category> findAllAvailableToMember(Member member);
}
