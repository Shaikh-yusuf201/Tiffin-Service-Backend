package com.tiffin.tiffin_service.auth.dto;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record LoginRequest(

        @NotBlank(message = "Phone number is required")
        @Pattern(
                regexp = "^[0-9+() -]{7,15}$",
                message = "Invalid phone number"
        )
        String phone,

        @NotBlank(message = "Password is required")
        @Size(max = 72, message = "Password is too long")
        String password

) {}
