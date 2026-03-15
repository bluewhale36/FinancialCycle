package com.bluewhale.financialcycle.security.repository;

import com.bluewhale.financialcycle.member.domain.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SecurityRepository extends JpaRepository<Member, String> {

    Optional<Member> findByLoginId(String username);
}
