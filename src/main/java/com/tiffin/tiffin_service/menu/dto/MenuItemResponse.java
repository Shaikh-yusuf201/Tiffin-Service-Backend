package com.tiffin.tiffin_service.menu.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MenuItemResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        String category,
        String imageUrl,
        Boolean isAvailable,
        Boolean isActive,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
