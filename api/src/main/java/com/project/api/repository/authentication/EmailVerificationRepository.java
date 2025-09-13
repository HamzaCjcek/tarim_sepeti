package com.project.api.repository.authentication;

import com.project.api.model.authentication.EmailVerification;
import com.project.api.model.authentication.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface EmailVerificationRepository extends JpaRepository<EmailVerification, String> {
    Optional<EmailVerification> findByUserAndVerificationCode(User user, String verificationCode);
    void deleteByCodeValidUntilBefore(LocalDateTime now);
}
