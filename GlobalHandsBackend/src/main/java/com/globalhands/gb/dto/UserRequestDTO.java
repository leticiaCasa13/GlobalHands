package com.globalhands.gb.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequestDTO(
        String firstName,
        String lastName,
        String email,
        String password




) {
}


