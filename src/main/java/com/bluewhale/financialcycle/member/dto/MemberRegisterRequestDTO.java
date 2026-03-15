package com.bluewhale.financialcycle.member.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record MemberRegisterRequestDTO(

        @NotBlank(message = "아이디를 입력해주세요.")
        String loginId,

        @NotBlank(message = "비밀번호를 입력해주세요.")
        String password,

        @NotBlank(message = "이름을 입력해주세요.")
        String name,

        @NotBlank(message = "이메일을 입력해주세요.")
        @Email
        String email,

        @Min(value = 1, message = "시작일은 1 이상이어야 합니다.")
        @Max(value = 28, message = "시작일은 28 이하이어야 합니다.") Integer cycleStartDay
) {

    public static MemberRegisterRequestDTO empty() {
        // 문자열은 빈 문자열("") 또는 null, 숫자는 기본값 1을 줍니다.
        return new MemberRegisterRequestDTO(null, null, null, null, 1);
    }
}