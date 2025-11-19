package com.jcaa.hexagonal.adapter.databases.sql;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "aplicaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AplicacionEntity {
    
    @Id
    @Column(name = "id", columnDefinition = "UUID")
    private UUID id;
    
    @Column(name = "nombre", nullable = false, unique = true, length = 100)
    private String nombre;
    
    @Column(name = "proveedor", nullable = false, length = 100)
    private String proveedor;
    
    @Column(name = "categoria", nullable = false, length = 100)
    private String categoria;
    
    @Column(name = "lenguaje_principal", nullable = false, length = 50)
    private String lenguajePrincipal;
    
    @Column(name = "lenguaje_secundario", length = 50)
    private String lenguajeSecundario;
    
    @Column(name = "usa_base_datos", nullable = false)
    private Boolean usaBaseDatos;
    
    @Column(name = "requiere_conexion_red", nullable = false)
    private Boolean requiereConexionRed;
    
    @Column(name = "num_bits", nullable = false)
    private Integer numBits;
    
    @Column(name = "sistema_operativo", nullable = false, length = 100)
    private String sistemaOperativo;
    
    @Column(name = "requisitos_hardware", columnDefinition = "TEXT")
    private String requisitosHardware;
    
    @Column(name = "licencia", nullable = false, length = 50)
    private String licencia;
    
    @Column(name = "precio", nullable = false, precision = 18, scale = 2)
    private BigDecimal precio;
    
    @Column(name = "descripcion", length = 500)
    private String descripcion;
    
    @Column(name = "web", length = 255)
    private String web;
    
    @Column(name = "correo", nullable = false, length = 255)
    private String correo;
    
    @Column(name = "tamano_instalador", nullable = false, precision = 18, scale = 2)
    private BigDecimal tamanoInstalador;
    
    @Column(name = "activa", nullable = false)
    private Boolean activa;
    
    @Column(name = "created_at", nullable = false, columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at", columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private LocalDateTime updatedAt;
}

