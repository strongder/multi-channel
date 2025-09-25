package com.example.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class AppException extends RuntimeException {
    private String message;
    private ErrorCode errorCode;

    public AppException( ErrorCode errorCode) {
        this.errorCode = errorCode;
    }
}
