package com.bluewhale.financialcycle.member.dto;

import com.bluewhale.financialcycle.member.domain.entity.Member;

public record MemberDTO(
        Long id,
        String loginId,
        String name,
        String email,
        Integer cycleStartDay
) {

    public static MemberDTO fromEntity(Member member) {
        return new MemberDTO(
                member.getId(),
                member.getLoginId(),
                member.getName(),
                member.getEmail(),
                member.getCycleStartDay()
        );
    }
}
