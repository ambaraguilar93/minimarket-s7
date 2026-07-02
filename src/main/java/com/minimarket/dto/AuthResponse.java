package com.minimarket.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "AuthResponse", description = "Respuesta de autenticación con el token JWT")
public class AuthResponse {

    @Schema(description = "Token JWT a usar en el header Authorization como 'Bearer {token}'", example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;

    public AuthResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}