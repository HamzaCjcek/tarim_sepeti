package com.project.api.dto.authentication.login;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoogleUserRequest {
    private String fullName;
    private String email;
}
