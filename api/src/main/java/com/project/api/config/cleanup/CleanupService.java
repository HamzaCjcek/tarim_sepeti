package com.project.api.config.cleanup;

import com.project.api.model.authentication.User;
import com.project.api.repository.authentication.EmailVerificationRepository;
import com.project.api.repository.authentication.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CleanupService {

    private final UserRepository userRepository;
    private final EmailVerificationRepository emailVerificationRepository;

    @Scheduled(fixedRate = 60 * 60 * 1000)
    @Transactional
    public void deleteUnverifiedUsers() {
        LocalDateTime cutoff = LocalDateTime.now().minusWeeks(1);
        List<User> oldUsers = userRepository.findByStatusAndCreatedAtBefore(0, cutoff);

        if (!oldUsers.isEmpty()) {
            userRepository.deleteAll(oldUsers);
            System.out.println(oldUsers.size() + " adet doğrulanmamış kullanıcı silindi.");
        }
    }
    @Scheduled(fixedRate = 600000)
    @Transactional //Spring’in yönetimindeki bir anotasyon ve amacı, bir metodun veritabanı işlemlerini tek bir bütün (transaction) olarak çalıştırmasını sağlamak.
    public void deleteExpiredVerifications() {
        emailVerificationRepository.deleteByCodeValidUntilBefore(LocalDateTime.now());
    }
}
