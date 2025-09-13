package com.project.tarim_sepeti.config;

import com.project.tarim_sepeti.api.UserApiFeignClient;
import com.project.tarim_sepeti.dto.authentication.login.GoogleResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2LoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final UserApiFeignClient userApiFeignClient;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;

        String email = token.getPrincipal().getAttribute("email");
        String fullName = token.getPrincipal().getAttribute("name");

        // API'ye Google register/login isteği
        GoogleResponse googleResponse = userApiFeignClient.googleRegister(fullName, email);

        // Session ekle
        request.getSession().setAttribute("loggedInUser", googleResponse.getFullName());

        // İsterse session süresini uzatabiliriz (remember-me)
        request.getSession().setMaxInactiveInterval(7 * 24 * 60 * 60); // 7 gün

        getRedirectStrategy().sendRedirect(request, response, "/");
    }

}



