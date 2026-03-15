package com.bluewhale.financialcycle.member.dto;

import com.bluewhale.financialcycle.member.domain.entity.Member;
import jakarta.validation.constraints.*;

public record MemberUpdateRequestDTO(
        @NotBlank(message = "이름을 입력해주세요.") String name,
        @NotBlank(message = "이메일을 입력해주세요.") @Email(message = "올바른 이메일 형식이 아닙니다.") String email,
        @Min(value = 1, message = "시작일은 1 이상이어야 합니다.")
        @Max(value = 28, message = "시작일은 28 이하이어야 합니다.") Integer cycleStartDay,

        // 비밀번호 변경용 (빈 값이면 변경하지 않음)
        String newPassword
) {
    public static MemberUpdateRequestDTO fromEntity(Member member) {
        return new MemberUpdateRequestDTO(
                member.getName(),
                member.getEmail(),
                member.getCycleStartDay(),
                null
        );
    }
}
