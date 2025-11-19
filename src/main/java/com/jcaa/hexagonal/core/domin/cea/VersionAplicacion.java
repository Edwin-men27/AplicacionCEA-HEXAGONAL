package com.jcaa.hexagonal.core.domin.cea;

import com.jcaa.hexagonal.core.domin.ValueObject;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class VersionAplicacion extends ValueObject {
    
    private final UUID versionId;
    private final String numeroVersion;
    private final LocalDate fechaPublicacion;
    private final String cambios;
    
    public VersionAplicacion(UUID versionId, String numeroVersion, LocalDate fechaPublicacion, String cambios) {
        if (versionId == null) {
            throw new IllegalArgumentException("El ID de la versión no puede ser nulo");
        }
        if (numeroVersion == null || numeroVersion.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de versión no puede estar vacío");
        }
        this.versionId = versionId;
        this.numeroVersion = numeroVersion.trim();
        this.fechaPublicacion = fechaPublicacion != null ? fechaPublicacion : LocalDate.now();
        this.cambios = cambios != null ? cambios.trim() : "";
    }
    
    public static VersionAplicacion create(String numeroVersion, LocalDate fechaPublicacion, String cambios) {
        return new VersionAplicacion(UUID.randomUUID(), numeroVersion, fechaPublicacion, cambios);
    }
    
    public UUID getVersionId() {
        return versionId;
    }
    
    public String getNumeroVersion() {
        return numeroVersion;
    }
    
    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }
    
    public String getCambios() {
        return cambios;
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(versionId);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        VersionAplicacion that = (VersionAplicacion) obj;
        return Objects.equals(versionId, that.versionId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(versionId);
    }
}

