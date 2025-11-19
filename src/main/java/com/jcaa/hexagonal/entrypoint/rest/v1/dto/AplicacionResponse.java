package com.jcaa.hexagonal.entrypoint.rest.v1.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class AplicacionResponse {
    
    private UUID id;
    private String nombre;
    private String proveedor;
    private String categoria;
    private String lenguajePrincipal;
    private String lenguajeSecundario;
    private boolean usaBaseDatos;
    private boolean requiereConexionRed;
    private int numBits;
    private String sistemaOperativo;
    private String requisitosHardware;
    private String licencia;
    private BigDecimal precio;
    private String descripcion;
    private String web;
    private String correo;
    private BigDecimal tamanoInstalador;
    private boolean activa;
    private List<VersionAplicacionResponse> versiones;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @Data
    @Builder
    public static class VersionAplicacionResponse {
        private UUID versionId;
        private String numeroVersion;
        private LocalDate fechaPublicacion;
        private String cambios;
    }
}

