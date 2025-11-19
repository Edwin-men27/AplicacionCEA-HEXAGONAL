package com.jcaa.hexagonal.core.service;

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
import com.jcaa.hexagonal.core.domin.exception.NotFoundException;
import com.jcaa.hexagonal.core.domin.exception.ValidationException;
import com.jcaa.hexagonal.core.port.AplicacionRepository;
import com.jcaa.hexagonal.core.service.dto.AplicacionDto;
import com.jcaa.hexagonal.core.service.mappers.AplicacionServiceMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
@Transactional
public class AplicacionService {
    
    private final AplicacionRepository aplicacionRepository;
    
    public AplicacionService(AplicacionRepository aplicacionRepository) {
        this.aplicacionRepository = aplicacionRepository;
    }
    
    public AplicacionDto registrarAplicacion(
            String nombre,
            String proveedor,
            String categoria,
            String lenguajePrincipal,
            String lenguajeSecundario,
            boolean usaBaseDatos,
            boolean requiereConexionRed,
            int numBits,
            String sistemaOperativo,
            String requisitosHardware,
            String licencia,
            BigDecimal precio,
            String descripcion,
            String web,
            String correo,
            BigDecimal tamanoInstalador) {
        
        NombreAplicacion nombreVo = new NombreAplicacion(nombre);
        
        if (aplicacionRepository.existsByNombre(nombreVo)) {
            throw new ValidationException("Ya existe una aplicación con el mismo nombre");
        }
        
        LicenciaTipo licenciaVo = new LicenciaTipo(licencia);
        Precio precioVo = new Precio(precio != null ? precio : BigDecimal.ZERO);
        Url webVo = null;
        if (requiereConexionRed) {
            webVo = new Url(web);
        } else if (web != null && !web.trim().isEmpty()) {
            webVo = new Url(web);
        }
        
        BigDecimal tamano = tamanoInstalador != null ? tamanoInstalador : BigDecimal.ONE;
        
        Aplicacion aplicacion = Aplicacion.create(
                nombreVo,
                proveedor,
                categoria,
                lenguajePrincipal,
                lenguajeSecundario,
                usaBaseDatos,
                requiereConexionRed,
                new NumBits(numBits),
                sistemaOperativo,
                requisitosHardware,
                licenciaVo,
                precioVo,
                descripcion,
                webVo,
                new EmailContacto(correo),
                new TamanoInstalador(tamano)
        );
        
        aplicacion = aplicacionRepository.save(aplicacion);
        return AplicacionServiceMapper.toDto(aplicacion);
    }
    
    @Transactional(readOnly = true)
    public Page<AplicacionDto> listarAplicaciones(Pageable pageable) {
        Page<Aplicacion> apps = aplicacionRepository.findAll(pageable);
        return apps.map(AplicacionServiceMapper::toDto);
    }
    
    @Transactional(readOnly = true)
    public AplicacionDto obtenerAplicacionPorId(UUID id) {
        Aplicacion aplicacion = aplicacionRepository.findById(new AplicacionId(id))
                .orElseThrow(() -> new NotFoundException("Aplicacion", id));
        return AplicacionServiceMapper.toDto(aplicacion);
    }
    
    public AplicacionDto actualizarAplicacion(
            UUID id,
            String descripcion,
            String categoria,
            String licencia,
            BigDecimal precio,
            String web,
            Boolean requiereConexionRed,
            Boolean usaBaseDatos,
            String requisitosHardware) {
        
        Aplicacion aplicacion = aplicacionRepository.findById(new AplicacionId(id))
                .orElseThrow(() -> new NotFoundException("Aplicacion", id));
        
        LicenciaTipo licenciaVo = licencia != null ? new LicenciaTipo(licencia) : null;
        Precio precioVo = precio != null ? new Precio(precio) : null;
        Url webVo = (web != null && !web.trim().isEmpty()) ? new Url(web) : null;
        
        aplicacion.actualizarDatos(
                descripcion,
                categoria,
                licenciaVo,
                precioVo,
                webVo,
                requiereConexionRed,
                usaBaseDatos,
                requisitosHardware
        );
        
        aplicacion = aplicacionRepository.save(aplicacion);
        return AplicacionServiceMapper.toDto(aplicacion);
    }
    
    public AplicacionDto cambiarEstadoConexion(UUID id, boolean requiereConexionRed, String web) {
        Aplicacion aplicacion = aplicacionRepository.findById(new AplicacionId(id))
                .orElseThrow(() -> new NotFoundException("Aplicacion", id));
        
        Url webVo = null;
        if (requiereConexionRed) {
            webVo = new Url(web);
        } else if (web != null && !web.trim().isEmpty()) {
            webVo = new Url(web);
        }
        
        aplicacion.cambiarEstadoConexion(requiereConexionRed, webVo);
        aplicacion = aplicacionRepository.save(aplicacion);
        return AplicacionServiceMapper.toDto(aplicacion);
    }
    
    public AplicacionDto cambiarLicencia(UUID id, String licencia, BigDecimal precio) {
        Aplicacion aplicacion = aplicacionRepository.findById(new AplicacionId(id))
                .orElseThrow(() -> new NotFoundException("Aplicacion", id));
        
        LicenciaTipo nuevaLicencia = new LicenciaTipo(licencia);
        Precio nuevoPrecio = precio != null ? new Precio(precio) : null;
        
        aplicacion.cambiarLicencia(nuevaLicencia, nuevoPrecio);
        aplicacion = aplicacionRepository.save(aplicacion);
        return AplicacionServiceMapper.toDto(aplicacion);
    }
    
    public AplicacionDto registrarVersion(
            UUID id,
            String numeroVersion,
            LocalDate fechaPublicacion,
            String cambios) {
        Aplicacion aplicacion = aplicacionRepository.findById(new AplicacionId(id))
                .orElseThrow(() -> new NotFoundException("Aplicacion", id));
        
        VersionAplicacion version = VersionAplicacion.create(numeroVersion, fechaPublicacion, cambios);
        aplicacion.registrarVersion(version);
        
        aplicacion = aplicacionRepository.save(aplicacion);
        return AplicacionServiceMapper.toDto(aplicacion);
    }
    
    public AplicacionDto activarAplicacion(UUID id) {
        Aplicacion aplicacion = aplicacionRepository.findById(new AplicacionId(id))
                .orElseThrow(() -> new NotFoundException("Aplicacion", id));
        aplicacion.activar();
        aplicacion = aplicacionRepository.save(aplicacion);
        return AplicacionServiceMapper.toDto(aplicacion);
    }
    
    public AplicacionDto desactivarAplicacion(UUID id) {
        Aplicacion aplicacion = aplicacionRepository.findById(new AplicacionId(id))
                .orElseThrow(() -> new NotFoundException("Aplicacion", id));
        aplicacion.desactivar();
        aplicacion = aplicacionRepository.save(aplicacion);
        return AplicacionServiceMapper.toDto(aplicacion);
    }
    
    @Transactional(readOnly = true)
    public boolean validarCompatibilidad(
            UUID id,
            String sistemaOperativoUsuario,
            int arquitecturaBitsUsuario) {
        Aplicacion aplicacion = aplicacionRepository.findById(new AplicacionId(id))
                .orElseThrow(() -> new NotFoundException("Aplicacion", id));
        
        boolean soCompatible = aplicacion.getSistemaOperativo().equalsIgnoreCase(sistemaOperativoUsuario);
        boolean bitsCompatibles = arquitecturaBitsUsuario >= aplicacion.getNumBits().getValue();
        
        if (!soCompatible || !bitsCompatibles) {
            throw new ValidationException("La aplicación no es compatible con el sistema indicado");
        }
        return true;
    }
}

