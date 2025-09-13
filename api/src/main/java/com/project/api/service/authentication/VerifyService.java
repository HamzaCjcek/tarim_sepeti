package com.project.api.service.authentication;

import com.project.api.model.authentication.EmailVerification;
import com.project.api.model.authentication.User;
import com.project.api.repository.authentication.EmailVerificationRepository;
import com.project.api.repository.authentication.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VerifyService {
    private final EmailVerificationRepository emailVerificationRepository;
    private final UserRepository userRepository;
    //VERİFY EMAİL
    public boolean verifyEmail(String email, String code) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        EmailVerification verification = emailVerificationRepository
                .findByUserAndVerificationCode(user, code)
                .orElse(null);

        if (verification != null && verification.getCodeValidUntil().isAfter(LocalDateTime.now())) {
            //EmailVerification status güncelle
            verification.setStatus(1);
            emailVerificationRepository.save(verification);

            //User status güncelle
            user.setStatus(1);  // veya role/status alanın neyse
            userRepository.save(user); // DB’ye kaydet

            return true;
        }
        return false;
    }
}
