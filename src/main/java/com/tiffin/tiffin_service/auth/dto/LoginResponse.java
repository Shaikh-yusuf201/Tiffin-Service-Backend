package com.tiffin.tiffin_service.auth.dto;



public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {}
