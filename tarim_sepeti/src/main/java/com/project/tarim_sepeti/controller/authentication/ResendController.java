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
@RequestMapping("/resend")
public class ResendController {

    private final UserApiFeignClient verificationApiClient; // Feign Client
    private final EmailService emailService;
    private final ResendService resendService;

    @GetMapping
    public String showVerifyResendForm(HttpSession session, Model model) {
        String email = (String) session.getAttribute("registerEmail");
        model.addAttribute("email", email != null ? email : "");
        return "authentication/verifyResend"; // verifyResend.html
    }

    @PostMapping()
    public String resendForRegister(@RequestParam(required = false) String email,
                                    HttpSession session,
                                    Model model) {
        return resendService.resendVerificationCode(email, session, model, "authentication/verifyResend");
    }


    @PostMapping("/verify")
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

        return "authentication/verifyResend";
    }
}
