package com.project.tarim_sepeti.dto.authentication.login;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoogleResponse {
    private String fullName;
    private String email;
    private int status;
}
