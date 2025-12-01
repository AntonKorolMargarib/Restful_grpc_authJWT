package com.margarib.shopapi.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "DTO for product image")
public class ProductImageDTO {
    @Schema(description = "Image ID", example = "550e8400-e29b-41d4-a716-446655440000")
    private String id;

    @Schema(description = "Image data as byte array")
    private byte[] image;

    @Schema(description = "Product ID", example = "1")
    private Integer productId;
}