package com.example.service.impl;

import com.example.dto.request.CreateUserRequest;
import com.example.dto.request.UpdateUserRequest;
import com.example.dto.response.UserResponse;
import com.example.exception.AppException;
import com.example.exception.ErrorCode;
import com.example.model.User;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceImpl implements UserService {
      UserRepository userRepository;
      ModelMapper modelMapper;

    @Override
    public UserResponse getInfo() {
       var context = SecurityContextHolder.getContext();
       String email = context.getAuthentication().getName();
       User user = userRepository.findByEmail(email)
               .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
       return modelMapper.map(user, UserResponse.class);
    }

    @Override
    public UserResponse getUserById(String id) {
        return null;
    }

    @Override
    public UserResponse createUser(CreateUserRequest request) {
        return null;
    }

    @Override
    public UserResponse updateUser(String id, UpdateUserRequest request) {
        return null;
    }

    @Override
    public void deleteUser(String id) {

    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> modelMapper.map(user, UserResponse.class))
                .toList();
    }
}
