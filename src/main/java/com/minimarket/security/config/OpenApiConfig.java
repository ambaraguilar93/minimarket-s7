package com.minimarket.security.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

        @Bean
        public OpenAPI minimarketOpenAPI() {
                final String securitySchemeName = "bearerAuth";

                return new OpenAPI()
                                .info(new Info()
                                                .title("Minimarket Plus API")
                                                .description("Documentación técnica de los microservicios de Minimarket Plus: "
                                                                + "gestión de productos, carritos, inventario, ventas y usuarios. "
                                                                + "Autenticación mediante JWT: usa POST /auth/login para obtener un token.")
                                                .version("v1.0")
                                                .contact(new Contact()
                                                                .name("Equipo de Desarrollo Minimarket Plus")
                                                                .email("soporte@minimarketplus.com"))
                                                .license(new License()
                                                                .name("Uso académico")))
                                .components(new Components()
                                                .addSecuritySchemes(securitySchemeName,
                                                                new SecurityScheme()
                                                                                .name(securitySchemeName)
                                                                                .type(SecurityScheme.Type.HTTP)
                                                                                .scheme("bearer")
                                                                                .bearerFormat("JWT")
                                                                                .description("Ingresa el token JWT obtenido en POST /auth/login")));
        }
}