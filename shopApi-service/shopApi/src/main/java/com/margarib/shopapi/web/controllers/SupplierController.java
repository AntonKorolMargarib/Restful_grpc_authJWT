package com.margarib.shopapi.web.controllers;

import com.margarib.shopapi.web.dto.AddressDTO;
import com.margarib.shopapi.web.dto.SupplierCreateDTO;
import com.margarib.shopapi.web.dto.SupplierDTO;
import com.margarib.shopapi.services.SupplierService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/suppliers")
@RequiredArgsConstructor
@Tag(name = "Supplier Management", description = "Endpoints for managing suppliers")
public class SupplierController {
    private final SupplierService supplierService;

    @Operation(summary = "Get all suppliers", description = "Retrieve a list of all suppliers with optional pagination")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of suppliers",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = SupplierDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid pagination parameters supplied")
    })
    @GetMapping
    public ResponseEntity<List<SupplierDTO>> getAllSuppliers(
            @Parameter(description = "Number of items to return") @RequestParam(required = false) Integer limit,
            @Parameter(description = "Offset for pagination") @RequestParam(required = false) Integer offset) {
        return ResponseEntity.ok(supplierService.getAllSuppliers(limit, offset));
    }


    @Operation(summary = "Get supplier by ID", description = "Retrieve a supplier by their ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Supplier found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = SupplierDTO.class))),
            @ApiResponse(responseCode = "404", description = "Supplier not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<SupplierDTO> getSupplierById(
            @Parameter(description = "ID of the supplier to be retrieved") @PathVariable Integer id) {
        return ResponseEntity.ok(supplierService.getSupplierById(id));
    }


    @Operation(summary = "Create a new supplier", description = "Register a new supplier in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Supplier created successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = SupplierDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid supplier data supplied")
    })
    @PostMapping
    public ResponseEntity<SupplierCreateDTO> createSupplier(
            @Parameter(description = "Supplier data to create") @Valid @RequestBody SupplierCreateDTO supplierCreateDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(supplierService.createSupplier(supplierCreateDTO));
    }


    @Operation(summary = "Update supplier's address", description = "Update the address of an existing supplier")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Address updated successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = SupplierDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid address data supplied"),
            @ApiResponse(responseCode = "404", description = "Supplier not found")
    })
    @PutMapping("/{id}/address")
    public ResponseEntity<SupplierDTO> updateSupplierAddress(
            @Parameter(description = "ID of the supplier to update") @PathVariable Integer id,
            @Parameter(description = "New address data") @Valid @RequestBody AddressDTO addressDTO) {
        return ResponseEntity.ok(supplierService.updateSupplierAddress(id, addressDTO));
    }


    @Operation(summary = "Delete a supplier", description = "Remove a supplier from the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Supplier deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Supplier not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplier(
            @Parameter(description = "ID of the supplier to be deleted") @PathVariable Integer id) {
        supplierService.deleteSupplier(id);
        return ResponseEntity.noContent().build();
    }
}
