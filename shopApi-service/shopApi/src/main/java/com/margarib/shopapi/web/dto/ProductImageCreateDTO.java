package com.margarib.shopapi.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

@Data
@Schema(description = "DTO for product image create")
public class ProductImageCreateDTO {
    @Schema(description = "Image data as byte array")
    private byte[] image;

    @Schema(description = "Product ID", example = "1")
    private Integer productId;

}
