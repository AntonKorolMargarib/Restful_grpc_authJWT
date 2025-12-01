package com.margarib.shopapi.web.controllers;

import com.margarib.authservice.grpc.AuthServiceGrpc;
import com.margarib.authservice.grpc.LoginUserRequest;
import com.margarib.authservice.grpc.RegisterUserRequest;
import com.margarib.authservice.grpc.ResetPasswordRequest;
import com.margarib.shopapi.web.dto.auth.AuthResponseDTO;
import com.margarib.shopapi.web.dto.auth.LoginRequestDTO;
import com.margarib.shopapi.web.dto.auth.RegisterRequestDTO;
import com.margarib.shopapi.web.dto.auth.ResetPasswordRequestDTO;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@Tag(name = "Authentication", description = "Endpoints for user registration and login")
public class AuthController {

    @GrpcClient("auth-service")
    private AuthServiceGrpc.AuthServiceBlockingStub authServiceBlockingStub;

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody RegisterRequestDTO request) {
        var grpcRequest = RegisterUserRequest.newBuilder()
                .setEmail(request.getEmail())
                .setFirstName(request.getFirstName())
                .setLastName(request.getLastName())
                .setPhoneNumber(request.getPhoneNumber() != null ? request.getPhoneNumber() : "")
                .setPassword(request.getPassword())
                .build();

        var grpcResponse = authServiceBlockingStub.registerUser(grpcRequest);
        return ResponseEntity.ok(new AuthResponseDTO(grpcResponse.getToken()));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        var grpcRequest = LoginUserRequest.newBuilder()
                .setEmail(request.getEmail())
                .setPassword(request.getPassword())
                .build();

        var grpcResponse = authServiceBlockingStub.loginUser(grpcRequest);
        return ResponseEntity.ok(new AuthResponseDTO(grpcResponse.getToken()));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequestDTO request) {
        var grpcRequest = ResetPasswordRequest.newBuilder()
                .setEmail(request.getEmail())
                .build();

        // Ответ от gRPC сервиса содержит success и message, мы можем просто вернуть сообщение
        var grpcResponse = authServiceBlockingStub.resetPassword(grpcRequest);
        return ResponseEntity.ok(grpcResponse.getMessage());
    }
}