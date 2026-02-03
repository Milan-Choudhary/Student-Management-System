package com.example.student_management_system.data_transfer_object;

public record StudentResponseDTO(
        String id,
        String name,
        int age,
        String email
) {
    // Password removed for security
}