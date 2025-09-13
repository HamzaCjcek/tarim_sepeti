package com.project.tarim_sepeti.dto.authentication.email;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class EmailVerificationResponse {
    private boolean success;
    private String message;
    private String verificationCode;
    private LocalDateTime codeValidUntil;
}