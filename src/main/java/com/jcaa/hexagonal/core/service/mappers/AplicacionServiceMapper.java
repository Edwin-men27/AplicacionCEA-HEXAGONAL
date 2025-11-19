package com.jcaa.hexagonal.core.service.mappers;

import com.jcaa.hexagonal.core.domin.cea.Aplicacion;
import com.jcaa.hexagonal.core.domin.cea.VersionAplicacion;
import com.jcaa.hexagonal.core.service.dto.AplicacionDto;

import java.util.List;
import java.util.stream.Collectors;

public class AplicacionServiceMapper {
    
    private AplicacionServiceMapper() {
    }
    
    public static AplicacionDto toDto(Aplicacion aplicacion) {
        List<AplicacionDto.VersionAplicacionDto> versiones = aplicacion.getVersiones().stream()
                .map(AplicacionServiceMapper::toDto)
                .collect(Collectors.toList());
        
        return AplicacionDto.builder()
                .id(aplicacion.getId().getValue())
                .nombre(aplicacion.getNombre().getValue())
                .proveedor(aplicacion.getProveedor())
                .categoria(aplicacion.getCategoria())
                .lenguajePrincipal(aplicacion.getLenguajePrincipal())
                .lenguajeSecundario(aplicacion.getLenguajeSecundario())
                .usaBaseDatos(aplicacion.isUsaBaseDatos())
                .requiereConexionRed(aplicacion.isRequiereConexionRed())
                .numBits(aplicacion.getNumBits().getValue())
                .sistemaOperativo(aplicacion.getSistemaOperativo())
                .requisitosHardware(aplicacion.getRequisitosHardware())
                .licencia(aplicacion.getLicencia().getValue())
                .precio(aplicacion.getPrecio().getValue())
                .descripcion(aplicacion.getDescripcion())
                .web(aplicacion.getWeb() != null ? aplicacion.getWeb().getValue() : null)
                .correo(aplicacion.getCorreo().getValue())
                .tamanoInstalador(aplicacion.getTamanoInstalador().getValue())
                .activa(aplicacion.isActiva())
                .versiones(versiones)
                .createdAt(aplicacion.getCreatedAt())
                .updatedAt(aplicacion.getUpdatedAt())
                .build();
    }
    
    private static AplicacionDto.VersionAplicacionDto toDto(VersionAplicacion version) {
        return AplicacionDto.VersionAplicacionDto.builder()
                .versionId(version.getVersionId())
                .numeroVersion(version.getNumeroVersion())
                .fechaPublicacion(version.getFechaPublicacion())
                .cambios(version.getCambios())
                .build();
    }
}

