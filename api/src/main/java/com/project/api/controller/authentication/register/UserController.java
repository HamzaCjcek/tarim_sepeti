package com.project.api.controller.authentication.register;

import com.project.api.dto.authentication.email.EmailVerificationResponse;
import com.project.api.model.authentication.EmailVerification;
import com.project.api.model.authentication.User;
import com.project.api.service.authentication.EmailVerificationService;
import com.project.api.service.authentication.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users/register")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final EmailVerificationService emailVerificationService;

    @PostMapping
    public ResponseEntity<?> register(@RequestParam String fullName,
                                      @RequestParam String email,
                                      @RequestParam String password) {
        try {
            // Kullanıcı oluşturma (validation UserService içinde)
            User user = userService.createUser(fullName, email, password);

            // Email doğrulama kaydı oluştur
            EmailVerification verification = emailVerificationService.createVerificationForUser(user);

            EmailVerificationResponse response = new EmailVerificationResponse();
            response.setVerificationCode(verification.getVerificationCode());
            response.setCodeValidUntil(verification.getCodeValidUntil());

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            // Validation hataları buradan döner
            return ResponseEntity.badRequest().body(
                    Map.of("success", false, "message", e.getMessage())
            );
        } catch (Exception e) {
            // Diğer hatalar
            return ResponseEntity.status(500).body(
                    Map.of("success", false, "message", "Bir hata oluştu!")
            );
        }
    }
}
