package com.bluewhale.financialcycle.member.repository;

import com.bluewhale.financialcycle.member.domain.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {

    Member findByLoginId(String loginId);
}
