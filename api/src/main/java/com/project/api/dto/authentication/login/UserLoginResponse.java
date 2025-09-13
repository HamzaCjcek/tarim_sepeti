package com.project.api.dto.authentication.login;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginResponse {
    private boolean success;
    private String message;
    private String fullName;
}
