package com.pictet.client_service.GlobalExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.pictet.client_service.ApiResponse.ApiResponse;

import ch.qos.logback.core.net.server.Client;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleUserNotFound(UserNotFoundException ex){
        return new ResponseEntity<>(new ApiResponse<>("error", ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Void>> handleTypeMismatch(MethodArgumentTypeMismatchException ex){
        return ResponseEntity.badRequest().body(new ApiResponse<>("error", "Invalid param format"));
    }

    @ExceptionHandler(ClientAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> handleClientAlreadyExists(ClientAlreadyExistsException ex){
        return new ResponseEntity<>(new ApiResponse<>("error", ex.getMessage()), HttpStatus.CONFLICT);
    }
    
}
