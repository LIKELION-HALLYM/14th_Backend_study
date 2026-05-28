package com.example.demo.global.common.response;


import org.springframework.http.HttpStatus;

public record SuccessResponse<T> (
        String message,
        int status,
        T data
)

    {
        public SuccessResponse<T> of(String message, HttpStatus status, T data) {
            return new SuccessResponse<T>(message, status.value(), data);
        }

}
