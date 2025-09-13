package com.project.tarim_sepeti.controller.authentication;

import com.project.tarim_sepeti.api.UserApiFeignClient;
import com.project.tarim_sepeti.dto.authentication.login.UserLoginRequest;
import com.project.tarim_sepeti.dto.authentication.login.UserLoginResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/login-form")
public class LoginController {

    private final UserApiFeignClient userApiFeignClient;

    @GetMapping
    public String showLoginForm() {
        return "authentication/login";
    }

    @PostMapping
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        @RequestParam(required = false) boolean rememberMe,
                        HttpServletRequest request,
                        HttpServletResponse response,
                        HttpSession session,
                        Model model) {

        UserLoginRequest requestDto = new UserLoginRequest();
        requestDto.setEmail(email);
        requestDto.setPassword(password);

        // API'ye Feign ile gönder
        UserLoginResponse loginResponse = userApiFeignClient.login(requestDto);

        if (loginResponse.isSuccess()) {
            session.setAttribute("loggedInUser", loginResponse.getFullName());

            // Eğer remember-me işaretlendiyse session süresini 7 gün yap
            if (rememberMe) {
                session.setMaxInactiveInterval(7 * 24 * 60 * 60); // 7 gün
            }

            return "authentication/users"; // login başarılı

        } else {
            // Hesap aktif değilse verify sayfasına yönlendir
            if (loginResponse.getMessage().contains("aktif değil")) {
                session.setAttribute("registerEmail", email); // verify sayfasında email hazır olsun
                model.addAttribute("error", "Hesabınız aktif değil, email doğrulama için lütfen aşağıya gidin!");
                model.addAttribute("showVerifyLink", true); // <--- showVerifyLink eklendi
            } else {
                model.addAttribute("error", loginResponse.getMessage());
                model.addAttribute("showVerifyLink", false); // verify link gösterme
            }
            return "authentication/login";
        }
    }
}



