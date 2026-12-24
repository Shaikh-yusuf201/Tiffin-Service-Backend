package com.tiffin.tiffin_service.menu.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record MenuItemRequest(

        @NotBlank(message = "Menu item name is required")
        @Size(max = 150, message = "Name cannot exceed 150 characters")
        String name,

        @Size(max = 1000, message = "Description cannot exceed 1000 characters")
        String description,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than zero")
        @Digits(integer = 8, fraction = 2, message = "Invalid price format")
        BigDecimal price,

        @NotBlank(message = "Category is required")
        @Size(max = 80, message = "Category cannot exceed 80 characters")
        String category,

        @Size(max = 500, message = "Image URL cannot exceed 500 characters")
        String imageUrl,

        Boolean isAvailable,

        Boolean isActive
) {}
