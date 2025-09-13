package com.project.api.service.authentication;

import com.project.api.model.authentication.User;
import com.project.api.repository.authentication.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GoogleService {
    private final UserRepository userRepository;
    public User findOrCreateGoogleUser(String fullName, String email) {
        return userRepository.findByEmail(email)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setFullName(fullName);
                    newUser.setEmail(email);
                    newUser.setPassword("GOOGLE_LOGIN"); // sabit şifre
                    newUser.setStatus(1); // Google login kullanıcıları aktif
                    return userRepository.save(newUser);
                });
    }
}
