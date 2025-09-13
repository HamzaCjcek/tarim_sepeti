package com.project.tarim_sepeti.api;

import com.project.tarim_sepeti.dto.authentication.login.GoogleResponse;
import com.project.tarim_sepeti.dto.authentication.login.UserLoginRequest;
import com.project.tarim_sepeti.dto.authentication.login.UserLoginResponse;
import com.project.tarim_sepeti.dto.authentication.email.EmailVerificationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "user-api", url = "http://127.0.0.1:9090")
public interface UserApiFeignClient {
    @PostMapping("/api/users/register")
    EmailVerificationResponse registerUser(@RequestParam String fullName,
                                           @RequestParam String email,
                                           @RequestParam String password);
    @PostMapping("/api/verify")
    boolean verifyEmail(@RequestParam String email, @RequestParam String code);
    @PostMapping("/api/login")
    UserLoginResponse login(@RequestBody UserLoginRequest request);
    @PostMapping("/api/email/resend")
    EmailVerificationResponse resendVerificationCode(@RequestParam String email);
    @PostMapping("/api/users/reset-password-request")
    EmailVerificationResponse requestPasswordReset(@RequestParam("email") String email);
    @PostMapping("/api/users/reset-password")
    boolean resetPassword(@RequestParam("email") String email,
                          @RequestParam("newPassword") String newPassword,
                          @RequestParam("verificationCode") String verificationCode);
    @PostMapping("/api/users/google")
    GoogleResponse googleRegister(@RequestParam String fullName,
                                  @RequestParam String email);
}
