package com.bluewhale.financialcycle.financial.common.service;

import com.bluewhale.financialcycle.financial.common.dto.CategoryDTO;
import com.bluewhale.financialcycle.financial.common.repository.CategoryRepository;
import com.bluewhale.financialcycle.member.domain.entity.Member;
import com.bluewhale.financialcycle.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {

    private final CategoryRepository categoryRepository;

    private final MemberService memberService;

    public List<CategoryDTO> getAvailableCategories(String memberLoginId) {
        // TODO : Service 계층 간 의존성 제거 고민 (현재는 MemberService 에서 Member 엔티티 조회 후 CategoryRepository 로 전달하는 방식)
        Member member = memberService.getMemberByLoginId(memberLoginId);
        return categoryRepository.findAllAvailableToMember(member)
                .stream()
                .map(CategoryDTO::fromEntity)
                .collect(Collectors.toList());
    }
}