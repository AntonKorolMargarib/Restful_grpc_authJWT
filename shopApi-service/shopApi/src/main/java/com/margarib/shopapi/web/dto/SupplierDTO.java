package com.margarib.shopapi.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(description = "DTO for supplier")
public class SupplierDTO {
    @Schema(description = "Supplier ID", example = "1")
    private Integer id;

    @NotBlank(message = "Supplier name cannot be blank")
    @Size(max = 100, message = "Supplier name must be less than 100 characters")
    @Schema(description = "Supplier name", example = "TechSupplier Inc.")
    private String name;

    @NotNull(message = "Address cannot be null")
    @Schema(description = "Supplier address")
    private AddressDTO address;

    @NotBlank(message = "Phone number cannot be blank")
    @Pattern(regexp = "^\\+?[0-9\\s-]+$", message = "Invalid phone number format")
    @Schema(description = "Phone number", example = "+7 123 456 7890")
    private String phoneNumber;

    @Email(message = "Email should be valid")
    @Size(max = 100, message = "Email must be less than 100 characters")
    @Schema(description = "Email address", example = "contact@techsupplier.com")
    private String email;
}
