package com.minimarket.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "LoginRequest", description = "Credenciales para iniciar sesión")
public class LoginRequest {

    @NotBlank
    @Schema(description = "Nombre de usuario", example = "admin", required = true)
    private String username;

    @NotBlank
    @Schema(description = "Contraseña", example = "test1234", required = true)
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}