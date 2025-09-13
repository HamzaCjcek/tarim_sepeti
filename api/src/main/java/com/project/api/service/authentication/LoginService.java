package com.project.api.service.authentication;

import com.project.api.dto.authentication.login.UserLoginRequest;
import com.project.api.dto.authentication.login.UserLoginResponse;
import com.project.api.model.authentication.User;
import com.project.api.repository.authentication.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    //Login USER
    public UserLoginResponse login(UserLoginRequest request) {
        UserLoginResponse response = new UserLoginResponse();

        String password = request.getPassword();

        // 1️⃣ Şifre en az 8 karakter olmalı
        if (password == null || password.length() < 8) {
            response.setSuccess(false);
            response.setMessage("Şifre en az 8 karakter olmalıdır!");
            return response;
        }

        // 2️⃣ En az 1 büyük harf
        if (!password.matches(".*[A-Z].*")) {
            response.setSuccess(false);
            response.setMessage("Şifre en az 1 büyük harf içermelidir!");
            return response;
        }

        // 3️⃣ En az 1 özel karakter (örn: !@#$%^&*()-_=+)
        if (!password.matches(".*[!@#$%^&*()\\-_=+].*")) {
            response.setSuccess(false);
            response.setMessage("Şifre en az 1 özel karakter içermelidir!");
            return response;
        }

        // 4️⃣ Kullanıcı var mı kontrolü
        User user = userRepository.findByEmail(request.getEmail()).orElse(null);
        if (user == null) {
            response.setSuccess(false);
            response.setMessage("Kullanıcı bulunamadı!");
            return response;
        }

        // 5️⃣ Kullanıcı aktif mi
        if (user.getStatus() != 1) {
            response.setSuccess(false);
            response.setMessage("Hesap doğrulanmamış veya aktif değil!");
            return response;
        }

        // 6️⃣ Şifre doğrulama
        if (!passwordEncoder.matches(password, user.getPassword())) {
            response.setSuccess(false);
            response.setMessage("Şifre yanlış!");
            return response;
        }

        // ✅ Başarılı giriş
        response.setSuccess(true);
        response.setMessage("Giriş başarılı!");
        response.setFullName(user.getFullName());
        return response;
    }

}
