package com.jcaa.hexagonal.entrypoint.rest.v1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AplicacionRequest {
    
    @NotBlank
    @Size(min = 3, max = 100)
    private String nombre;
    
    @NotBlank
    private String proveedor;
    
    @NotBlank
    private String categoria;
    
    @NotBlank
    private String lenguajePrincipal;
    
    private String lenguajeSecundario;
    
    @NotNull
    private Boolean usaBaseDatos;
    
    @NotNull
    private Boolean requiereConexionRed;
    
    @NotNull
    private Integer numBits;
    
    @NotBlank
    private String sistemaOperativo;
    
    private String requisitosHardware;
    
    @NotBlank
    private String licencia;
    
    @NotNull
    @Min(0)
    private BigDecimal precio;
    
    @Size(max = 500)
    private String descripcion;
    
    private String web;
    
    @NotBlank
    @Email
    private String correo;
    
    @NotNull
    @Min(1)
    private BigDecimal tamanoInstalador;
}

