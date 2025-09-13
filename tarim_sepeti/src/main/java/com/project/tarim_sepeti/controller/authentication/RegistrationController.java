package com.project.tarim_sepeti.controller.authentication;

import com.project.tarim_sepeti.api.UserApiFeignClient;
import com.project.tarim_sepeti.dto.authentication.email.EmailVerificationResponse;
import com.project.tarim_sepeti.service.authentication.email.EmailService;
import feign.FeignException;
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
@RequestMapping("/register")
public class RegistrationController {

    private final UserApiFeignClient userService;
    private final EmailService emailService;

    @GetMapping
    public String showForm() {
        return "authentication/register"; // register.html
    }

    @PostMapping
    public String registerUser(@RequestParam String fullName,
                               @RequestParam String email,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {
        try {
            EmailVerificationResponse response = userService.registerUser(fullName, email, password);

            // Success kontrolünü kaldırıyoruz
            // Mail gönder
            emailService.sendVerificationEmail(email, response.getVerificationCode());

            // Session’a email kaydet
            session.setAttribute("registerEmail", email);

            // Verify sayfasına yönlendir
            return "redirect:/verify";

        } catch (FeignException e) {
            // API’den dönen JSON’u string olarak al
            String body = e.contentUTF8();
            String message = "Sunucu hatası!";

            if (body.contains("message")) {
                int start = body.indexOf("message") + 10;
                int end = body.indexOf("\"", start);
                message = body.substring(start, end);
            }

            model.addAttribute("error", message);
            return "authentication/register";
        }
    }


}
