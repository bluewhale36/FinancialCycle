package com.bluewhale.financialcycle.financial.common.model.provider.actual;

import com.bluewhale.financialcycle.financial.actual.domain.entity.ActualRecord;
import com.bluewhale.financialcycle.financial.actual.repository.ActualRecordRepository;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class ActualRecordProvider {

    private final ActualRecordRepository actualRecordRepository;

    /**
     * 특정 주기의 모든 실제 발생 내역을 조회하고 날짜별로 매핑하여 반환합니다.
     */
    public Map<LocalDate, List<ActualRecord>> getRecordsGroupedByDate(Member member, LocalDate startDate, LocalDate endDate) {

        List<ActualRecord> records = actualRecordRepository.findAllByMemberAndTransactionDateBetween(member, startDate, endDate);

        // LocalDate 를 키로, 해당 날짜에 일어난 ActualRecord 리스트를 값으로 갖는 Map 반환
        return records.stream()
                .collect(Collectors.groupingBy(ActualRecord::getTransactionDate));
    }
}
