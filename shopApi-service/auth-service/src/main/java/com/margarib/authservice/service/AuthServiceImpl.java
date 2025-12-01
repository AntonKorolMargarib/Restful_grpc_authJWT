package com.margarib.authservice.service;

import com.margarib.authservice.grpc.*;
import com.margarib.authservice.datasource.entities.User;
import com.margarib.authservice.datasource.repositories.UserRepository;
import com.margarib.authservice.util.JwtUtil;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Optional;

@GrpcService
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl extends  AuthServiceGrpc.AuthServiceImplBase{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public void registerUser(RegisterUserRequest request, StreamObserver<AuthResponse> responseObserver) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            responseObserver.onError(Status.ALREADY_EXISTS.withDescription("User with this email already exists").asRuntimeException());
            return;
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail());
        AuthResponse response = AuthResponse.newBuilder().setToken(token).build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void loginUser(LoginUserRequest request, StreamObserver<AuthResponse> responseObserver) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        if (userOptional.isEmpty() || !passwordEncoder.matches(request.getPassword(), userOptional.get().getPassword())) {
            responseObserver.onError(Status.UNAUTHENTICATED.withDescription("Invalid email or password").asRuntimeException());
            return;
        }

        String token = jwtUtil.generateToken(request.getEmail());
        AuthResponse response = AuthResponse.newBuilder().setToken(token).build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void resetPassword(ResetPasswordRequest request, StreamObserver<SimpleResponse> responseObserver) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        if (userOptional.isEmpty()) {
            responseObserver.onError(Status.NOT_FOUND.withDescription("User not found").asRuntimeException());
            return;
        }

        String newPassword = generateRandomPassword();
        User user = userOptional.get();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        // ЗАГЛУШКА: Вывод нового пароля в консоль вместо отправки на почту
        log.warn("Password reset for user '{}'. New password: {}", user.getEmail(), newPassword);

        SimpleResponse response = SimpleResponse.newBuilder()
                .setSuccess(true)
                .setMessage("A new password has been generated and logged.")
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }


    @Override
    public void validateToken(ValidateTokenRequest request, StreamObserver<ValidateTokenResponse> responseObserver) {
        boolean isValid = jwtUtil.validateToken(request.getToken());
        ValidateTokenResponse.Builder responseBuilder = ValidateTokenResponse.newBuilder().setIsValid(isValid);

        if (isValid) {
            String email = jwtUtil.getEmailFromToken(request.getToken());
            responseBuilder.setEmail(email);
        }

        responseObserver.onNext(responseBuilder.build());
        responseObserver.onCompleted();
    }

    private String generateRandomPassword() {
        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[12]; // 16-символьный пароль в Base64
        random.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    // Метод ChangePassword не был запрошен в контроллере, но его реализация будет выглядеть так:
    @Override
    public void changePassword(ChangePasswordRequest request, StreamObserver<SimpleResponse> responseObserver) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        if (userOptional.isEmpty() || !passwordEncoder.matches(request.getOldPassword(), userOptional.get().getPassword())) {
            responseObserver.onError(Status.UNAUTHENTICATED.withDescription("Invalid email or old password").asRuntimeException());
            return;
        }

        User user = userOptional.get();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        SimpleResponse response = SimpleResponse.newBuilder().setSuccess(true).setMessage("Password changed successfully").build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}