package com.jcaa.hexagonal.entrypoint.rest.v1.documentation;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión de Aplicaciones - CEA Aplicación")
                        .version("1.0.0")
                        .description("API REST diseñada para el CEA de Aplicación, enfocada en el registro, consulta y" +
                                " administración de aplicaciones usando Arquitectura Hexagonal y DDD."))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("JWT token")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }
}
