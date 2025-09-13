package com.project.api.service.authentication;

import com.project.api.config.code.VerificationCodeGenerator;
import com.project.api.model.authentication.EmailVerification;
import com.project.api.model.authentication.User;
import com.project.api.repository.authentication.EmailVerificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor //FINAL ile işaretli olanlar için otomatik kurucu method oluşturur
public class EmailVerificationService {

    private final EmailVerificationRepository emailVerificationRepository;
    private final VerificationCodeGenerator verificationCodeGenerator;

    //Create Email for USER
    public EmailVerification createVerificationForUser(User user) {
        EmailVerification verification = new EmailVerification();
        verification.setUser(user);
        verification.setVerificationCode(verificationCodeGenerator.generateVerificationCode());
        verification.setCodeValidUntil(LocalDateTime.now().plusMinutes(1));

        return emailVerificationRepository.save(verification);
    }

}
