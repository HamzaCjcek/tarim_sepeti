package com.project.api.controller.authentication.email;

import com.project.api.dto.authentication.email.EmailVerificationResponse;
import com.project.api.model.authentication.EmailVerification;
import com.project.api.model.authentication.User;
import com.project.api.repository.authentication.UserRepository;
import com.project.api.service.authentication.EmailVerificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/email/resend")
@RequiredArgsConstructor
public class EmailVerificationController {

    private final UserRepository userRepository;
    private final EmailVerificationService emailVerificationService;

    // Kayıtlı ama aktif olmayan kullanıcı için kodu tekrar oluştur ve dön
    @PostMapping
    public ResponseEntity<EmailVerificationResponse> resendVerificationCode(@RequestParam String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Kullanıcı bulunamadı"));

        if (user.getStatus() == 1) {
            return ResponseEntity.badRequest().build();
        }

        // Yeni doğrulama kodu oluştur
        EmailVerification verification = emailVerificationService.createVerificationForUser(user);

        // Mail gönderme client tarafında yapılacak, burada sadece response dönüyoruz
        EmailVerificationResponse response = new EmailVerificationResponse();
        response.setVerificationCode(verification.getVerificationCode());
        response.setCodeValidUntil(verification.getCodeValidUntil());

        return ResponseEntity.ok(response);
    }
}

