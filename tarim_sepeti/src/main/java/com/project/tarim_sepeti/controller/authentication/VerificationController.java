package com.project.tarim_sepeti.controller.authentication;

import com.project.tarim_sepeti.api.UserApiFeignClient;
import com.project.tarim_sepeti.service.authentication.email.EmailService;
import com.project.tarim_sepeti.service.authentication.resend.ResendService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/verify")
public class VerificationController {
    private final UserApiFeignClient verificationApiClient;
    private final EmailService emailService;
    private final ResendService resendService;

    @GetMapping
    public String showVerifyForm(HttpSession session, Model model) {
        // Login sırasında set edilen email session’dan al
        String email = (String) session.getAttribute("registerEmail");

        // API’den tekrar kod gönder
       /* if (email != null) {
            EmailVerificationResponse response = verificationApiClient.resendVerificationCode(email);
            emailService.sendVerificationEmail(email, response.getVerificationCode());
        }*/

        model.addAttribute("email", email != null ? email : "");
        return "authentication/verify"; // verify.html
    }

    @PostMapping
    public String verify(@RequestParam String email,
                         @RequestParam String code,
                         HttpSession session,
                         Model model) {

        boolean verified = verificationApiClient.verifyEmail(email, code);

        if (verified) {
            model.addAttribute("message", "✅ Email doğrulandı!");
            model.addAttribute("error", null);

            // Session’da varsa temizle
            session.removeAttribute("registerEmail");
        } else {
            model.addAttribute("error", "❌ Kod yanlış veya süresi doldu!");
            model.addAttribute("message", null);
        }

        return "authentication/verify";
    }
    @PostMapping("/resend")
    public String resendForProfile(@RequestParam(required = false) String email,
                                   HttpSession session,
                                   Model model) {
        return resendService.resendVerificationCode(email, session, model, "authentication/verify");
    }
}
