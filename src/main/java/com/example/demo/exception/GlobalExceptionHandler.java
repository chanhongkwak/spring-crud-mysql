package com.example.demo.exception;

import com.example.demo.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUserNotFound(UserNotFoundException ex, WebRequest request) {

        String path = request.getDescription(false)  // "uri=/users/999" 이런 문자열
                .replace("uri=", "");   // " /users/999" 만 남게 처리

        return new ErrorResponse(
                HttpStatus.NOT_FOUND.value(), // 404
                ex.getMessage(),              // "User with ID 999 not found"
                path                          // "/users/999"
        );
    }
}
