package com.project.api.dto.authentication.email;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class EmailVerificationResponse {
    private String verificationCode;
    private LocalDateTime codeValidUntil;
}