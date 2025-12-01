package com.margarib.shopapi.web.dto.auth;

import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Data
public class ResetPasswordRequestDTO {
    @NotBlank @Email
    private String email;
}