package com.bluewhale.financialcycle.member.service;

import com.bluewhale.financialcycle.member.domain.entity.Member;
import com.bluewhale.financialcycle.member.dto.MemberDTO;
import com.bluewhale.financialcycle.member.dto.MemberRegisterRequestDTO;
import com.bluewhale.financialcycle.member.dto.MemberUpdateRequestDTO;
import com.bluewhale.financialcycle.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerMember(MemberRegisterRequestDTO registerRequest) {
        memberRepository.save(Member.create(registerRequest, passwordEncoder));
    }

    public Member getMemberByLoginId(String loginId) {
        return memberRepository.findByLoginId(loginId).orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));
    }

    public MemberDTO getMemberDTOByLoginId(String loginId) {
        return MemberDTO.fromEntity(getMemberByLoginId(loginId));
    }

    public MemberUpdateRequestDTO getMemberUpdateRequestByLoginId(String loginId) {
        return MemberUpdateRequestDTO.fromEntity(getMemberByLoginId(loginId));
    }

    @Transactional
    public void updateMember(String loginId, MemberUpdateRequestDTO updateRequest) {
        Member expectedMember = getMemberByLoginId(loginId);

        expectedMember.update(updateRequest, passwordEncoder);
        memberRepository.save(expectedMember);
    }
}
