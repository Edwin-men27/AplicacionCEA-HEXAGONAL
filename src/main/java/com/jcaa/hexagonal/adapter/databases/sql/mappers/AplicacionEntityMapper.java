package com.jcaa.hexagonal.adapter.databases.sql.mappers;

import com.jcaa.hexagonal.adapter.databases.sql.AplicacionEntity;
import com.jcaa.hexagonal.adapter.databases.sql.AplicacionVersionEntity;
import com.jcaa.hexagonal.core.domin.cea.Aplicacion;
import com.jcaa.hexagonal.core.domin.cea.AplicacionId;
import com.jcaa.hexagonal.core.domin.cea.EmailContacto;
import com.jcaa.hexagonal.core.domin.cea.LicenciaTipo;
import com.jcaa.hexagonal.core.domin.cea.NombreAplicacion;
import com.jcaa.hexagonal.core.domin.cea.NumBits;
import com.jcaa.hexagonal.core.domin.cea.Precio;
import com.jcaa.hexagonal.core.domin.cea.TamanoInstalador;
import com.jcaa.hexagonal.core.domin.cea.Url;
import com.jcaa.hexagonal.core.domin.cea.VersionAplicacion;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AplicacionEntityMapper {
    
    private AplicacionEntityMapper() {
    }
    
    public static AplicacionEntity toEntity(Aplicacion domain) {
        AplicacionEntity entity = AplicacionEntity.builder()
                .id(domain.getId().getValue())
                .nombre(domain.getNombre().getValue())
                .proveedor(domain.getProveedor())
                .categoria(domain.getCategoria())
                .lenguajePrincipal(domain.getLenguajePrincipal())
                .lenguajeSecundario(domain.getLenguajeSecundario())
                .usaBaseDatos(domain.isUsaBaseDatos())
                .requiereConexionRed(domain.isRequiereConexionRed())
                .numBits(domain.getNumBits().getValue())
                .sistemaOperativo(domain.getSistemaOperativo())
                .requisitosHardware(domain.getRequisitosHardware())
                .licencia(domain.getLicencia().getValue())
                .precio(domain.getPrecio().getValue())
                .descripcion(domain.getDescripcion())
                .web(domain.getWeb() != null ? domain.getWeb().getValue() : null)
                .correo(domain.getCorreo().getValue())
                .tamanoInstalador(domain.getTamanoInstalador().getValue())
                .activa(domain.isActiva())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
        return entity;
    }
    
    public static Aplicacion toDomain(
            AplicacionEntity entity,
            List<AplicacionVersionEntity> versionesEntities) {
        List<VersionAplicacion> versiones = new ArrayList<>();
        if (versionesEntities != null) {
            versiones = versionesEntities.stream()
                    .map(AplicacionEntityMapper::toDomain)
                    .collect(Collectors.toList());
        }
        
        return Aplicacion.reconstitute(
                new AplicacionId(entity.getId()),
                new NombreAplicacion(entity.getNombre()),
                entity.getProveedor(),
                entity.getCategoria(),
                entity.getLenguajePrincipal(),
                entity.getLenguajeSecundario(),
                Boolean.TRUE.equals(entity.getUsaBaseDatos()),
                Boolean.TRUE.equals(entity.getRequiereConexionRed()),
                new NumBits(entity.getNumBits()),
                entity.getSistemaOperativo(),
                entity.getRequisitosHardware(),
                new LicenciaTipo(entity.getLicencia()),
                new Precio(entity.getPrecio()),
                entity.getDescripcion(),
                entity.getWeb() != null ? new Url(entity.getWeb()) : null,
                new EmailContacto(entity.getCorreo()),
                new TamanoInstalador(entity.getTamanoInstalador()),
                Boolean.TRUE.equals(entity.getActiva()),
                versiones,
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
    
    public static List<AplicacionVersionEntity> toVersionEntities(Aplicacion domain, AplicacionEntity parent) {
        return domain.getVersiones().stream()
                .map(v -> AplicacionVersionEntity.builder()
                        .versionId(v.getVersionId())
                        .aplicacion(parent)
                        .numeroVersion(v.getNumeroVersion())
                        .fechaPublicacion(v.getFechaPublicacion())
                        .cambios(v.getCambios())
                        .build())
                .collect(Collectors.toList());
    }
    
    private static VersionAplicacion toDomain(AplicacionVersionEntity entity) {
        return new VersionAplicacion(
                entity.getVersionId(),
                entity.getNumeroVersion(),
                entity.getFechaPublicacion(),
                entity.getCambios()
        );
    }
}

