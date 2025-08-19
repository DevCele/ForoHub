package com.alura.forohub.dto.auth;

public record TokenResponse(String token, String tokenType, long expiresInSeconds) {}
