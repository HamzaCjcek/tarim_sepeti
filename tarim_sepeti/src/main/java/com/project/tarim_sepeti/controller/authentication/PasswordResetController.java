package com.project.tarim_sepeti.controller.authentication;

import com.project.tarim_sepeti.api.UserApiFeignClient;
import com.project.tarim_sepeti.dto.authentication.email.EmailVerificationResponse;
import com.project.tarim_sepeti.service.authentication.email.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class PasswordResetController {

    private final UserApiFeignClient userApiFeignClient;
    private final EmailService emailService; // Client tarafında mail gönderimi

    // Şifremi unuttum formu
    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "authentication/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String requestPasswordReset(@RequestParam String email, Model model) {
        try {
            EmailVerificationResponse response = userApiFeignClient.requestPasswordReset(email);

            // Mail gönderimi Client tarafında
            emailService.sendVerificationEmail(email, response.getVerificationCode());

            model.addAttribute("message", "✅ Şifre sıfırlama kodu mailinize gönderildi!");
        } catch (Exception e) {
            model.addAttribute("error", "❌ Şifre sıfırlama isteği başarısız!");
        }
        return "authentication/reset-password";
    }

    // Şifre sıfırlama formu
    @GetMapping("/reset-password")
    public String showResetPasswordForm(@RequestParam(required = false) String email, Model model) {
        model.addAttribute("email", email);
        return "authentication/reset-password";
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String email,
                                @RequestParam String verificationCode,
                                @RequestParam String newPassword,
                                @RequestParam String confirmPassword,
                                Model model) {

        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("error", "❌ Şifreler eşleşmiyor!");
            model.addAttribute("email", email);
            return "authentication/reset-password";
        }

        boolean success = userApiFeignClient.resetPassword(email, newPassword, verificationCode);

        if (success) {
            model.addAttribute("message", "✅ Şifreniz başarıyla güncellendi!");
        } else {
            model.addAttribute("error", "❌ Kod hatalı veya süresi geçmiş.");
        }

        model.addAttribute("email", email);
        return "authentication/login";
    }
}
