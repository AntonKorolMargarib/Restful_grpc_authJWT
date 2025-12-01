package com.margarib.shopapi.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
@Schema(description = "DTO for address")
public class AddressDTO {
    @Schema(description = "Address ID", example = "1")
    private Integer id;

    @NotBlank(message = "Country cannot be blank")
    @Size(max = 100, message = "Country must be less than 100 characters")
    @Schema(description = "Country name", example = "Russia")
    private String country;

    @NotBlank(message = "City cannot be blank")
    @Size(max = 100, message = "City must be less than 100 characters")
    @Schema(description = "City name", example = "Moscow")
    private String city;

    @NotBlank(message = "Street cannot be blank")
    @Size(max = 200, message = "Street must be less than 200 characters")
    @Schema(description = "Street name", example = "Lenina")
    private String street;

    @NotBlank(message = "House number cannot be blank")
    @Size(max = 10, message = "House number must be less than 10 characters")
    @Schema(description = "House number", example = "10A")
    private String houseNumber;

    @Size(max = 10, message = "Apartment number must be less than 10 characters")
    @Schema(description = "Apartment number", example = "42", nullable = true)
    private String apartmentNumber;

    @NotBlank(message = "Postal code cannot be blank")
    @Pattern(regexp = "^\\d{6}$", message = "Postal code must be 6 digits")
    @Schema(description = "Postal code", example = "123456")
    private String postalCode;
}
