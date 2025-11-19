package com.jcaa.hexagonal.entrypoint.rest.v1.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AplicacionVersionRequest {
    
    @NotBlank
    private String numeroVersion;
    
    private LocalDate fechaPublicacion;
    
    private String cambios;
}

