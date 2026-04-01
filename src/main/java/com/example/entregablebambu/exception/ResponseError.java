package com.example.entregablebambu.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data

public class ResponseError {
    private String message;
    private int status;
    private LocalDateTime timestamp;
}
