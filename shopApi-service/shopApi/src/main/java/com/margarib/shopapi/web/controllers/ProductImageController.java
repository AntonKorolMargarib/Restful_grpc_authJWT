package com.margarib.shopapi.web.controllers;

import com.margarib.shopapi.web.dto.ProductImageCreateDTO;
import com.margarib.shopapi.web.dto.ProductImageDTO;
import com.margarib.shopapi.services.ProductImageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/v1/product-images")
@RequiredArgsConstructor
@Tag(name = "Product Image Management", description = "Endpoints for managing product images")
public class ProductImageController {
    private final ProductImageService productImageService;

    @Operation(summary = "Get product image by ID", description = "Retrieve a product image by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Image found",
                    content = @Content(mediaType = "application/octet-stream",
                            schema = @Schema(type = "string", format = "binary"))),
            @ApiResponse(responseCode = "404", description = "Image not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getImageById(
            @Parameter(description = "ID of the image to be retrieved") @PathVariable String id) {
        ProductImageDTO imageDTO = productImageService.getImageById(id);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imageDTO.getImage());
    }


    @Operation(summary = "Get product image by product ID", description = "Retrieve a product image by product ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Image found",
                    content = @Content(mediaType = "application/octet-stream",
                            schema = @Schema(type = "string", format = "binary"))),
            @ApiResponse(responseCode = "404", description = "Image or product not found")
    })
    @GetMapping("/product/{productId}")
    public ResponseEntity<byte[]> getImageByProductId(
            @Parameter(description = "ID of the product") @PathVariable Integer productId) {
        ProductImageDTO imageDTO = productImageService.getImageByProductId(productId);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imageDTO.getImage());
    }


    @Operation(summary = "Upload product image", description = "Upload an image for a product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Image uploaded successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProductImageDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid image data supplied"),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @PostMapping("/product/{productId}")
    public ResponseEntity<ProductImageCreateDTO> uploadImage(
            @Parameter(description = "ID of the product") @PathVariable Integer productId,
            @Parameter(description = "Image file to upload") @RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(productImageService.uploadProductImage(productId, file));
    }


    @Operation(summary = "Update product image", description = "Update an existing product image")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Image updated successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProductImageDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid image data supplied"),
            @ApiResponse(responseCode = "404", description = "Image not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProductImageDTO> updateImage(
            @Parameter(description = "ID of the image to update") @PathVariable String id,
            @Parameter(description = "New image file") @RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(productImageService.updateImage(id, file));
    }


    @Operation(summary = "Delete product image", description = "Delete a product image by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Image deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Image not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(
            @Parameter(description = "ID of the image to be deleted") @PathVariable String id) {
        productImageService.deleteImage(id);
        return ResponseEntity.noContent().build();
    }
}
