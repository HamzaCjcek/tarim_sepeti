package com.project.api.service.authentication;

import com.project.api.model.authentication.EmailVerification;
import com.project.api.model.authentication.User;
import com.project.api.repository.authentication.EmailVerificationRepository;
import com.project.api.repository.authentication.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailVerificationService emailVerificationService;
    private final EmailVerificationRepository emailVerificationRepository;

    /**
     * 1. Şifre sıfırlama talebi (kod üret ve DB’ye kaydet)
     * Mail gönderimi Client tarafından yapılacak
     */
    public EmailVerification generatePasswordResetCode(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        // Doğrulama kodu oluştur ve DB’ye kaydet
        return emailVerificationService.createVerificationForUser(user);
    }

    /**
     * 2. Şifreyi sıfırlama
     */
    public boolean resetPassword(String email, String newPassword, String verificationCode) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        // Kod doğrulama
        EmailVerification verification = emailVerificationRepository
                .findByUserAndVerificationCode(user, verificationCode)
                .orElseThrow(() -> new RuntimeException("Kod hatalı veya bulunamadı"));

        // Kod süresi kontrolü
        if (verification.getCodeValidUntil().isBefore(LocalDateTime.now())) {
            return false;
        }

        // Şifreyi güncelle
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        // Kod kullanıldıktan sonra sil
        emailVerificationRepository.delete(verification);

        return true;
    }
}

