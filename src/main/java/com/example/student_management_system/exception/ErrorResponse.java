package com.example.student_management_system.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor // Added for better compatibility with JSON serializers
public class ErrorResponse {

    private int status;
    private String message;
    private Map<String, String> errors;

}