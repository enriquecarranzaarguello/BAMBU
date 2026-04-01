package com.example.entregablebambu.exception;

import lombok.Builder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@RestControllerAdvice

public class GlobalExceptionHandle {
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ResponseError> handleRuntime(RuntimeException ex) {

        ResponseError error = ResponseError.builder()
                .message(ex.getMessage())
                .status(HttpStatus.BAD_REQUEST.value())
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ResponseError> handleNotFound(NoSuchElementException ex) {

        ResponseError error = ResponseError.builder()
                .message("El Elemento no ha sido encontrado")
                .status(HttpStatus.NOT_FOUND.value())
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<ResponseError> handleForbidden(SecurityException ex) {

        ResponseError error = ResponseError.builder()
                .message("Usuario sin permisos necesarios")
                .status(HttpStatus.FORBIDDEN.value())
                .timestamp(LocalDateTime.now())
                .build();


        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }
}

