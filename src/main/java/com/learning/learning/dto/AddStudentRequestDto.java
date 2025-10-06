package com.learning.learning.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddStudentRequestDto {

    @NotBlank(message = "Name is mandatory")
    @Size(min = 4, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @Email
    @NotBlank(message = "Email is mandatory")
    private String email;
}
