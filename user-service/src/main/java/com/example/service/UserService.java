package com.example.service;

import com.example.dto.request.CreateUserRequest;
import com.example.dto.request.UpdateUserRequest;
import com.example.dto.response.UserResponse;
import com.example.model.User;

import java.util.List;

public interface UserService {
    UserResponse getInfo();
    UserResponse getUserById(String id);
    UserResponse createUser(CreateUserRequest request);
    UserResponse updateUser(String id, UpdateUserRequest request);
    void deleteUser(String id);
    List<UserResponse> getAllUsers();
}
