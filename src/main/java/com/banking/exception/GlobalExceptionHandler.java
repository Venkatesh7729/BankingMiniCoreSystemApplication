package com.banking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.banking.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>>
    handleResourceNotFound(
            ResourceNotFoundException ex) {

        return new ResponseEntity<>(
                new ApiResponse<>(
                        false,
                        ex.getMessage(),
                        null),
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(
            InsufficientBalanceException.class)
    public ResponseEntity<ApiResponse<Object>>
    handleBalanceException(
            InsufficientBalanceException ex) {

        return new ResponseEntity<>(
                new ApiResponse<>(
                        false,
                        ex.getMessage(),
                        null),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(
            InvalidTransactionException.class)
    public ResponseEntity<ApiResponse<Object>>
    handleTransactionException(
            InvalidTransactionException ex) {

        return new ResponseEntity<>(
                new ApiResponse<>(
                        false,
                        ex.getMessage(),
                        null),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(
            MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>>
    handleValidationException(
            MethodArgumentNotValidException ex) {

        String error =
                ex.getBindingResult()
                  .getFieldError()
                  .getDefaultMessage();

        return new ResponseEntity<>(
                new ApiResponse<>(
                        false,
                        error,
                        null),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>>
    handleException(Exception ex) {

        return new ResponseEntity<>(
                new ApiResponse<>(
                        false,
                        ex.getMessage(),
                        null),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}