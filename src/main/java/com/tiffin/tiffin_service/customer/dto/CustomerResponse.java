package com.tiffin.tiffin_service.customer.dto;


public record CustomerResponse(
        Long id,
        String name,
        String email,
        String phone,
        String role,
        String status
) {}

