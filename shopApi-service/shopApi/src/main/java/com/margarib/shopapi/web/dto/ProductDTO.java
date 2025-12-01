package com.margarib.shopapi.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "DTO for product")
public class ProductDTO {
    @Schema(description = "Product ID", example = "1")
    private Integer id;

    @NotBlank(message = "Product name cannot be blank")
    @Size(max = 100, message = "Product name must be less than 100 characters")
    @Schema(description = "Product name", example = "Refrigerator")
    private String name;

    @NotBlank(message = "Category cannot be blank")
    @Size(max = 50, message = "Category must be less than 50 characters")
    @Schema(description = "Product category", example = "Kitchen appliances")
    private String category;

    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be positive")
    @Schema(description = "Product price", example = "999.99")
    private BigDecimal price;

    @NotNull(message = "Available stock cannot be null")
    @PositiveOrZero(message = "Available stock must be positive or zero")
    @Schema(description = "Available stock quantity", example = "10")
    private Integer availableStock;

    @Size(max = 1000, message = "Description must be less than 1000 characters")
    @Schema(description = "Product description", example = "Energy efficient refrigerator with frost-free technology")
    private String description;

    @NotNull(message = "Supplier ID cannot be null")
    @Schema(description = "Supplier ID", example = "1")
    private Integer supplierId;
}

