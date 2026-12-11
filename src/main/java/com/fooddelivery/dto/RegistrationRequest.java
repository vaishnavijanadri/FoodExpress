package com.fooddelivery.dto;

public record RegistrationRequest(
        String name,
        String email,
        String password,
        String phone
) {
}
