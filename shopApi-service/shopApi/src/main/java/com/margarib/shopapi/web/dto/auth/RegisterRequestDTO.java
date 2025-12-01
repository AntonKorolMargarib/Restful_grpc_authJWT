package com.margarib.shopapi.web.dto.auth;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class RegisterRequestDTO {
    @NotBlank @Email
    private String email;
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    private String phoneNumber;
    @NotBlank @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;
}