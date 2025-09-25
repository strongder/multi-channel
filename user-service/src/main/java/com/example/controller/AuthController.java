package com.example.controller;

import com.example.dto.request.AuthRequest;
import com.example.dto.request.CreateUserRequest;
import com.example.dto.request.IntrospectRequest;
import com.example.dto.response.ApiResponse;
import com.example.dto.response.IntrospectResponse;
import com.example.service.impl.AuthenticationService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = lombok.AccessLevel.PRIVATE)
public class AuthController {
    AuthenticationService authService;

    @PostMapping("/login")
    public ApiResponse login(@RequestBody AuthRequest request) {
       return ApiResponse.builder()
                .code(200)
                .data(authService.authenticate(request))
                .message("Login successful")
                .build();
    }

    @PostMapping("/introspect")
    public ApiResponse authenticate(@RequestBody IntrospectRequest request) {
        var result = authService.introspect(request);
        return ApiResponse.success(result);
    }
}
