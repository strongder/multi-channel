package com.example.exception;

import com.example.dto.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalHandleException {
    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse> handleAppException(AppException e) {
        ApiResponse response = new ApiResponse();
        response.setCode(Integer.parseInt(e.getErrorCode().name()));
        response.setMessage(e.getMessage());
        response.setData(null);
        return ResponseEntity.status(500).body(response);
    }
}
