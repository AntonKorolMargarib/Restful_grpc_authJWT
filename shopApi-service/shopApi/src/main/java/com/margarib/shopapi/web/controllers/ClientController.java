package com.margarib.shopapi.web.controllers;

import com.margarib.shopapi.services.ClientService;
import com.margarib.shopapi.web.dto.AddressDTO;
import com.margarib.shopapi.web.dto.ClientCreateDTO;
import com.margarib.shopapi.web.dto.ClientDTO;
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
@RequestMapping("/v1/clients")
@RequiredArgsConstructor
@Tag(name = "Client Management", description = "Endpoints for managing clients")
public class ClientController {
    private final ClientService clientService;

    @Operation(summary = "Get all clients", description = "Retrieve a list of all clients with optional pagination")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of clients",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ClientDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid pagination parameters supplied")
    })
    @GetMapping
    public ResponseEntity<List<ClientDTO>> getAllClients(
            @Parameter(description = "Number of items to return") @RequestParam(required = false) Integer limit,
            @Parameter(description = "Offset for pagination") @RequestParam(required = false) Integer offset) {
        return ResponseEntity.ok(clientService.getAllClients(limit, offset));
    }


    @Operation(summary = "Get client by ID", description = "Retrieve a client by their ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Client found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ClientDTO.class))),
            @ApiResponse(responseCode = "404", description = "Client not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> getClientById(
            @Parameter(description = "ID of the client to be retrieved") @PathVariable Integer id) {
        return ResponseEntity.ok(clientService.getClientById(id));
    }


    @Operation(summary = "Get clients by name and surname", description = "Retrieve clients by their name and surname")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Clients found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ClientDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid name or surname supplied")
    })
    @GetMapping("/search")
    public ResponseEntity<List<ClientDTO>> getClientsByNameAndSurname(
            @Parameter(description = "Client's name") @RequestParam String name,
            @Parameter(description = "Client's surname") @RequestParam String surname) {
        return ResponseEntity.ok(clientService.getClientsByNameAndSurname(name, surname));
    }


    @Operation(summary = "Create a new client", description = "Register a new client in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Client created successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ClientDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid client data supplied")
    })
    @PostMapping
    public ResponseEntity<ClientCreateDTO> createClient(
            @Parameter(description = "Client data to create") @Valid @RequestBody ClientCreateDTO clientDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.createClient(clientDTO));
    }


    @Operation(summary = "Update client's address", description = "Update the address of an existing client")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Address updated successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ClientDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid address data supplied"),
            @ApiResponse(responseCode = "404", description = "Client not found")
    })
    @PutMapping("/{id}/address")
    public ResponseEntity<ClientDTO> updateClientAddress(
            @Parameter(description = "ID of the client to update") @PathVariable Integer id,
            @Parameter(description = "New address data") @Valid @RequestBody AddressDTO addressDTO) {
        return ResponseEntity.ok(clientService.updateClientAddress(id, addressDTO));
    }


    @Operation(summary = "Delete a client", description = "Remove a client from the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Client deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Client not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(
            @Parameter(description = "ID of the client to be deleted") @PathVariable Integer id) {
        clientService.deleteClient(id);
        return ResponseEntity.noContent().build();
    }
}
