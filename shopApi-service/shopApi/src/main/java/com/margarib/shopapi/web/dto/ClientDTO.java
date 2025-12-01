package com.margarib.shopapi.web.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "DTO for client")
public class ClientDTO {
    @Schema(description = "Client ID", example = "1")
    private Integer id;

    @NotBlank(message = "Client name cannot be blank")
    @Size(max = 50, message = "Client name must be less than 50 characters")
    @Schema(description = "Client first name", example = "Ivan")
    private String clientName;

    @NotBlank(message = "Client surname cannot be blank")
    @Size(max = 50, message = "Client surname must be less than 50 characters")
    @Schema(description = "Client last name", example = "Ivanov")
    private String clientSurname;

    @NotNull(message = "Birthday cannot be null")
    @Past(message = "Birthday must be in the past")
    @JsonFormat(pattern = "dd-MM-yyyy")
    @Schema(description = "Client birthday", example = "01-01-1990")
    private LocalDate birthday;

    @NotBlank(message = "Gender cannot be blank")
    @Size(max = 10, message = "Gender must be less than 10 characters")
    @Schema(description = "Client gender", example = "male")
    private String gender;

    @Schema(description = "Client registration date", example = "2023-01-01T12:00:00")
    private String registrationDate;

    @NotNull(message = "Address cannot be null")
    @Schema(description = "Client address")
    private AddressDTO address;
}