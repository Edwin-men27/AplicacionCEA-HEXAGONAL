package com.jcaa.hexagonal.entrypoint.rest.v1.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AplicacionUpdateRequest {
    
    private String descripcion;
    private String categoria;
    private String licencia;
    private BigDecimal precio;
    private String web;
    private Boolean requiereConexionRed;
    private Boolean usaBaseDatos;
    private String requisitosHardware;
}

