package com.margarib.shopapi.web.dto.auth;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class LoginRequestDTO {
    @NotBlank @Email
    private String email;
    @NotBlank
    private String password;
}