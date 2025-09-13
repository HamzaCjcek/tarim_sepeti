package com.project.api.service.authentication;

import com.project.api.enums.Role;
import com.project.api.model.authentication.User;
import com.project.api.repository.authentication.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User createUser(String fullName, String email, String password) {
        // Email zaten var mı?
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email zaten kayıtlı!");
        }

        // Ad Soyad kontrolü: sadece harf ve boşluk
        if (!fullName.matches("^[a-zA-ZçÇğĞıİöÖşŞüÜ\\s]+$")) {
            throw new IllegalArgumentException("Ad ve soyad sadece harflerden oluşmalıdır!");
        }

        // Şifre kuralları:
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Şifre en az 8 karakter olmalıdır!");
        }
        if (!password.matches(".*[A-Z].*")) {
            throw new IllegalArgumentException("Şifre en az 1 büyük harf içermelidir!");
        }
        if (!password.matches(".*[a-z].*")) {
            throw new IllegalArgumentException("Şifre en az 1 küçük harf içermelidir!");
        }
        if (!password.matches(".*\\d.*")) {
            throw new IllegalArgumentException("Şifre en az 1 rakam içermelidir!");
        }
        if (!password.matches(".*[!@#$%^&*()\\-_=+].*")) {
            throw new IllegalArgumentException("Şifre en az 1 özel karakter içermelidir!");
        }

        // Kullanıcı oluştur
        User user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(Role.buyer);

        return userRepository.save(user);
    }
}


