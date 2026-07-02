package com.minimarket.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "RegisterRequest", description = "Datos para registrar un nuevo usuario")
public class RegisterRequest {

    @NotBlank
    @Schema(description = "Nombre de usuario (debe ser único)", example = "cliente2", required = true)
    private String username;

    @NotBlank
    @Schema(description = "Contraseña en texto plano (se guarda hasheada con BCrypt)", example = "test1234", required = true)
    private String password;

    @Schema(description = "Rol a asignar (CLIENTE, CAJERO o ADMINISTRADOR). Si se omite, se asigna CLIENTE por defecto.", example = "CLIENTE")
    private String rol;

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

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}