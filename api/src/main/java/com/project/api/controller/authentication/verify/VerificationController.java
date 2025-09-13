package com.project.api.controller.authentication.verify;

import com.project.api.service.authentication.VerifyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/verify")
@RequiredArgsConstructor
public class VerificationController {

    private final VerifyService verifyService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Boolean> verifyEmail(@RequestParam String email,
                                               @RequestParam String code) {
        boolean result = verifyService.verifyEmail(email, code);
        return ResponseEntity.ok(result); // JSON true/false döner
    }

}