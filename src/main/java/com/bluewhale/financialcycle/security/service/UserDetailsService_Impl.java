package com.bluewhale.financialcycle.security.service;

import com.bluewhale.financialcycle.member.domain.entity.Member;
import com.bluewhale.financialcycle.security.entity.UserDetails_Impl;
import com.bluewhale.financialcycle.security.repository.SecurityRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsService_Impl implements UserDetailsService {

    private final SecurityRepository securityRepository;

    @Override
    public @NonNull UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {

        Member member = securityRepository.findByLoginId(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return new UserDetails_Impl(member);
    }
}
