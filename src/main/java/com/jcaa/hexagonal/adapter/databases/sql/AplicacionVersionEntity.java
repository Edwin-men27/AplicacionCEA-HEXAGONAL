package com.jcaa.hexagonal.adapter.databases.sql;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "aplicacion_versiones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AplicacionVersionEntity {
    
    @Id
    @Column(name = "version_id", columnDefinition = "UUID")
    private UUID versionId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aplicacion_id", nullable = false, columnDefinition = "UUID")
    private AplicacionEntity aplicacion;
    
    @Column(name = "numero_version", nullable = false, length = 20)
    private String numeroVersion;
    
    @Column(name = "fecha_publicacion", nullable = false)
    private LocalDate fechaPublicacion;
    
    @Column(name = "cambios", columnDefinition = "TEXT")
    private String cambios;
}

