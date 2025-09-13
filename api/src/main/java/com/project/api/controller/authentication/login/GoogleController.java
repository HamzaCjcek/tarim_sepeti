package com.project.api.controller.authentication.login;

import com.project.api.model.authentication.User;
import com.project.api.service.authentication.GoogleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/google")
@RequiredArgsConstructor
public class GoogleController {

    private final GoogleService googleService;
    @PostMapping
    public User googleRegister(@RequestParam String fullName,
                               @RequestParam String email) {
        return googleService.findOrCreateGoogleUser(fullName, email);
    }
}
