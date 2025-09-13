package com.project.api.controller.authentication.password;

import com.project.api.dto.authentication.email.EmailVerificationResponse;
import com.project.api.service.authentication.PasswordResetService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class PasswordController {

    private final PasswordResetService passwordResetService;

    // 1. Şifre sıfırlama kodu oluştur
    @PostMapping("/reset-password-request")
    public EmailVerificationResponse requestPasswordReset(@RequestParam String email) {
        var verification = passwordResetService.generatePasswordResetCode(email);
        EmailVerificationResponse response = new EmailVerificationResponse();
        response.setVerificationCode(verification.getVerificationCode());
        return response;
    }

    // 2. Şifreyi güncelle
    @PostMapping("/reset-password")
    public boolean resetPassword(@RequestParam String email,
                                 @RequestParam String newPassword,
                                 @RequestParam String verificationCode) {
        return passwordResetService.resetPassword(email, newPassword, verificationCode);
    }
}
