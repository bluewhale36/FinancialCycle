package com.bluewhale.financialcycle.security.entity;

import com.bluewhale.financialcycle.member.domain.entity.Member;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
public class UserDetails_Impl implements UserDetails {

    private final Member member;

    @Override
    public @NonNull Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("MEMBER"));
    }

    @Override
    public @Nullable String getPassword() {
        return member.getPassword();
    }

    @Override
    public @NonNull String getUsername() {
        return member.getLoginId();
    }

    @Override
    public boolean isEnabled() {
        return member.isEnabled();
    }
}
