package com.bluewhale.financialcycle.main.service;

import com.bluewhale.financialcycle.financial.common.dto.BudgetPlannerDTO;
import com.bluewhale.financialcycle.financial.common.model.manager.BudgetPlannerManager;
import com.bluewhale.financialcycle.main.dto.DashboardDTO;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import com.bluewhale.financialcycle.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BudgetPlannerService {

    private final MemberRepository memberRepository;
    private final BudgetPlannerManager budgetPlannerManager;

    /**
     * 메인 대시보드 화면에 필요한 모든 데이터를 가공하여 반환합니다.
     */
    public DashboardDTO getDashboardInfo(String loginId, LocalDate targetDate) {

        // 1. 회원 정보 조회 (Repository 접근은 Service 에서 담당)
        Member member = memberRepository.findByLoginId(loginId);
        if (member == null) {
            throw new IllegalArgumentException("존재하지 않는 사용자입니다.");
        }

        // 2. 타겟 날짜 설정 (파라미터가 null 이면 오늘 날짜)
        LocalDate dateToCalculate = (targetDate != null) ? targetDate : LocalDate.now();

        // 3. Manager 를 통해 핵심 캘린더 데이터 생성
        BudgetPlannerDTO planner = budgetPlannerManager.generatePlanner(member, dateToCalculate);

        // 4. 화면(View) 렌더링에 필요한 추가 데이터 연산
        int emptyCells = planner.cycleStartDate().getDayOfWeek().getValue() % 7;
        LocalDate prevCycleDate = planner.cycleStartDate().minusMonths(1);
        LocalDate nextCycleDate = planner.cycleStartDate().plusMonths(1);

        // 5. 통합 DTO 로 조립하여 반환
        return new DashboardDTO(planner, member.getName(), emptyCells, prevCycleDate, nextCycleDate);
    }
}
