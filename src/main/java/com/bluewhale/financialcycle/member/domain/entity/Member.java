package com.bluewhale.financialcycle.member.domain.entity;

import com.bluewhale.financialcycle.common.domain.entity.BaseTimeEntity;
import com.bluewhale.financialcycle.member.dto.MemberRegisterRequestDTO;
import com.bluewhale.financialcycle.member.dto.MemberUpdateRequestDTO;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Entity
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@Getter
@Table(name = "member")
public class Member extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "login_id")
    private String loginId;

    @Column(name = "password")
    private String password;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name = "cycle_start_day")
    private int cycleStartDay;

    @Column(name = "is_enabled")
    private boolean isEnabled;

    public static Member create(MemberRegisterRequestDTO registerRequest, PasswordEncoder passwordEncoder) {
        if (registerRequest == null) {
            throw new IllegalArgumentException("Register Request DTO cannot be null.");
        }

        return Member.builder()
                .loginId(registerRequest.loginId())
                .password(passwordEncoder.encode(registerRequest.password()))
                .name(registerRequest.name())
                .email(registerRequest.email())
                .cycleStartDay(registerRequest.cycleStartDay())
                .isEnabled(true)
                .build();
    }

    public void update(MemberUpdateRequestDTO updateRequest, PasswordEncoder passwordEncoder) {
        if (updateRequest == null) {
            throw new IllegalArgumentException("Update Request DTO cannot be null.");
        }

        this.name = updateRequest.name();
        this.email = updateRequest.email();
        this.cycleStartDay = updateRequest.cycleStartDay();

        if (updateRequest.newPassword() != null && !updateRequest.newPassword().isEmpty()) {
            this.password = passwordEncoder.encode(updateRequest.newPassword());
        }
    }
}
