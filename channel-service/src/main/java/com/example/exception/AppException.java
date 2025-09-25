package com.example.exception;

import lombok.Data;

@Data
public class AppException extends RuntimeException {
    private String message;
    private ErrorCode errorCode;

    public AppException(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }
}
