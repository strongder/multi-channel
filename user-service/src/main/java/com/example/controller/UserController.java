package com.example.controller;

import com.example.dto.response.ApiResponse;
import com.example.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = lombok.AccessLevel.PRIVATE)
public class UserController {

    UserService userService;

    @GetMapping
    public ApiResponse getAllUsers() {
        return ApiResponse.builder()
                .code(200)
                .message("Success")
                .data(userService.getAllUsers())
                .build();
    }
}
