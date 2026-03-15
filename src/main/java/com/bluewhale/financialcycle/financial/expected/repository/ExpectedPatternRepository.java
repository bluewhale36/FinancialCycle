package com.bluewhale.financialcycle.financial.expected.repository;

import com.bluewhale.financialcycle.financial.expected.domain.entity.ExpectedPattern;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpectedPatternRepository extends JpaRepository<ExpectedPattern, Long> {

    @Query("SELECT ep FROM ExpectedPattern ep WHERE ep.member = :member AND ep.isEnabled = true")
    List<ExpectedPattern> findAllByMemberAndIsEnabledIsTrue(Member member);

}
