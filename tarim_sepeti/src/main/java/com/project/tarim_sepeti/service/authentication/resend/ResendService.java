package com.project.tarim_sepeti.service.authentication.resend;

import com.project.tarim_sepeti.api.UserApiFeignClient;
import com.project.tarim_sepeti.dto.authentication.email.EmailVerificationResponse;
import com.project.tarim_sepeti.service.authentication.email.EmailService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
@RequiredArgsConstructor
public class ResendService {

    private final UserApiFeignClient verificationApiClient;
    private final EmailService emailService;

    public String resendVerificationCode(String email, HttpSession session, Model model, String view) {
        if (email == null || email.isEmpty()) {
            email = (String) session.getAttribute("registerEmail");
            if (email == null) {
                return "redirect:/verify";
            }
        }

        // API’den yeni kod al
        EmailVerificationResponse response = verificationApiClient.resendVerificationCode(email);

        // Mail gönder
        emailService.sendVerificationEmail(email, response.getVerificationCode());

        // Session ve model update
        session.setAttribute("registerEmail", email);
        model.addAttribute("email", email);
        model.addAttribute("message", "✅ Yeni doğrulama kodu gönderildi!");

        return view; // hangi sayfaya gideceğini service çağıran belirler
    }
}
