package com.project.tarim_sepeti.dto.authentication.login;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginResponse {
    private boolean success;
    private String message;
    private String fullName;
}
