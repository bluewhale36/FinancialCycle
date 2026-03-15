package com.bluewhale.financialcycle.financial.actual.repository;

import com.bluewhale.financialcycle.financial.actual.domain.entity.ActualRecord;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ActualRecordRepository extends JpaRepository<ActualRecord, Long> {

    List<ActualRecord> findAllByMemberAndTransactionDateBetween(Member member, LocalDate startDate, LocalDate endDate);
}
