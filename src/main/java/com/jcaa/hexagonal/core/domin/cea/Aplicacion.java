package com.jcaa.hexagonal.core.domin.cea;

import com.jcaa.hexagonal.core.domin.AggregateRoot;
import com.jcaa.hexagonal.core.domin.exception.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Aplicacion extends AggregateRoot {
    
    private AplicacionId id;
    private NombreAplicacion nombre;
    private String proveedor;
    private String categoria;
    private String lenguajePrincipal;
    private String lenguajeSecundario;
    private boolean usaBaseDatos;
    private boolean requiereConexionRed;
    private NumBits numBits;
    private String sistemaOperativo;
    private String requisitosHardware;
    private LicenciaTipo licencia;
    private Precio precio;
    private String descripcion;
    private Url web;
    private EmailContacto correo;
    private TamanoInstalador tamanoInstalador;
    private boolean activa;
    private final List<VersionAplicacion> versiones = new ArrayList<>();
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    private Aplicacion() {
    }
    
    private Aplicacion(
            AplicacionId id,
            NombreAplicacion nombre,
            String proveedor,
            String categoria,
            String lenguajePrincipal,
            String lenguajeSecundario,
            boolean usaBaseDatos,
            boolean requiereConexionRed,
            NumBits numBits,
            String sistemaOperativo,
            String requisitosHardware,
            LicenciaTipo licencia,
            Precio precio,
            String descripcion,
            Url web,
            EmailContacto correo,
            TamanoInstalador tamanoInstalador) {
        this.id = id;
        this.nombre = nombre;
        this.proveedor = requireNotBlank(proveedor, "El proveedor es obligatorio");
        this.categoria = requireNotBlank(categoria, "La categoría es obligatoria");
        this.lenguajePrincipal = requireNotBlank(lenguajePrincipal, "El lenguaje principal es obligatorio");
        this.lenguajeSecundario = normalizeOptional(lenguajeSecundario);
        this.usaBaseDatos = usaBaseDatos;
        this.requiereConexionRed = requiereConexionRed;
        this.numBits = Objects.requireNonNull(numBits, "numBits es obligatorio");
        this.sistemaOperativo = requireNotBlank(sistemaOperativo, "El sistema operativo es obligatorio");
        this.requisitosHardware = requisitosHardware != null ? requisitosHardware.trim() : null;
        this.licencia = Objects.requireNonNull(licencia, "La licencia es obligatoria");
        this.precio = Objects.requireNonNull(precio, "El precio es obligatorio");
        this.descripcion = descripcion != null ? descripcion.trim() : null;
        this.web = web;
        this.correo = Objects.requireNonNull(correo, "El correo de contacto es obligatorio");
        this.tamanoInstalador = Objects.requireNonNull(tamanoInstalador, "El tamaño del instalador es obligatorio");
        this.activa = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
        
        validateInvariants();
    }
    
    public static Aplicacion create(
            NombreAplicacion nombre,
            String proveedor,
            String categoria,
            String lenguajePrincipal,
            String lenguajeSecundario,
            boolean usaBaseDatos,
            boolean requiereConexionRed,
            NumBits numBits,
            String sistemaOperativo,
            String requisitosHardware,
            LicenciaTipo licencia,
            Precio precio,
            String descripcion,
            Url web,
            EmailContacto correo,
            TamanoInstalador tamanoInstalador) {
        return new Aplicacion(
                AplicacionId.newId(),
                nombre,
                proveedor,
                categoria,
                lenguajePrincipal,
                lenguajeSecundario,
                usaBaseDatos,
                requiereConexionRed,
                numBits,
                sistemaOperativo,
                requisitosHardware,
                licencia,
                precio,
                descripcion,
                web,
                correo,
                tamanoInstalador
        );
    }
    
    public static Aplicacion reconstitute(
            AplicacionId id,
            NombreAplicacion nombre,
            String proveedor,
            String categoria,
            String lenguajePrincipal,
            String lenguajeSecundario,
            boolean usaBaseDatos,
            boolean requiereConexionRed,
            NumBits numBits,
            String sistemaOperativo,
            String requisitosHardware,
            LicenciaTipo licencia,
            Precio precio,
            String descripcion,
            Url web,
            EmailContacto correo,
            TamanoInstalador tamanoInstalador,
            boolean activa,
            List<VersionAplicacion> versiones,
            LocalDateTime createdAt,
            LocalDateTime updatedAt) {
        Aplicacion aplicacion = new Aplicacion(
                id,
                nombre,
                proveedor,
                categoria,
                lenguajePrincipal,
                lenguajeSecundario,
                usaBaseDatos,
                requiereConexionRed,
                numBits,
                sistemaOperativo,
                requisitosHardware,
                licencia,
                precio,
                descripcion,
                web,
                correo,
                tamanoInstalador
        );
        aplicacion.activa = activa;
        aplicacion.versiones.clear();
        if (versiones != null) {
            aplicacion.versiones.addAll(versiones);
        }
        aplicacion.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        aplicacion.updatedAt = updatedAt;
        return aplicacion;
    }
    
    private void validateInvariants() {
        if (usaBaseDatos && (requisitosHardware == null || requisitosHardware.isBlank())) {
            throw new ValidationException("Los requisitos de hardware son obligatorios si la aplicación usa base de datos");
        }
        if (licencia.isGratuita() && precio.getValue().compareTo(BigDecimal.ZERO) != 0) {
            throw new ValidationException("Si la licencia es gratuita, el precio debe ser 0");
        }
        if (descripcion != null && descripcion.length() > 500) {
            throw new ValidationException("La descripción no puede superar los 500 caracteres");
        }
        if (requiereConexionRed && web == null) {
            throw new ValidationException("La URL web es obligatoria si la aplicación requiere conexión a la red");
        }
        if (tamanoInstalador.getValue().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("El tamaño del instalador debe ser mayor que 0");
        }
    }
    
    private void markUpdated() {
        this.updatedAt = LocalDateTime.now();
    }
    
    private static String requireNotBlank(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException(message);
        }
        return value.trim();
    }
    
    private static String normalizeOptional(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
    
    public void actualizarDatos(
            String nuevaDescripcion,
            String nuevaCategoria,
            LicenciaTipo nuevaLicencia,
            Precio nuevoPrecio,
            Url nuevaWeb,
            Boolean nuevoRequiereConexionRed,
            Boolean nuevoUsaBaseDatos,
            String nuevosRequisitosHardware) {
        
        if (nuevaDescripcion != null) {
            this.descripcion = nuevaDescripcion.trim();
        }
        if (nuevaCategoria != null && !nuevaCategoria.trim().isEmpty()) {
            this.categoria = nuevaCategoria.trim();
        }
        if (nuevoUsaBaseDatos != null) {
            this.usaBaseDatos = nuevoUsaBaseDatos;
        }
        if (nuevoRequiereConexionRed != null) {
            this.requiereConexionRed = nuevoRequiereConexionRed;
        }
        if (nuevosRequisitosHardware != null) {
            this.requisitosHardware = normalizeOptional(nuevosRequisitosHardware);
        }
        if (nuevaLicencia != null) {
            this.licencia = nuevaLicencia;
        }
        if (nuevoPrecio != null) {
            this.precio = nuevoPrecio;
        }
        if (nuevaWeb != null || Boolean.FALSE.equals(this.requiereConexionRed)) {
            this.web = nuevaWeb;
        }
        
        validateInvariants();
        markUpdated();
    }
    
    public void cambiarEstadoConexion(boolean requiereConexion, Url nuevaWeb) {
        this.requiereConexionRed = requiereConexion;
        if (requiereConexion) {
            if (nuevaWeb == null && this.web == null) {
                throw new ValidationException("La URL web es obligatoria si la aplicación requiere conexión a la red");
            }
            if (nuevaWeb != null) {
                this.web = nuevaWeb;
            }
        } else {
            this.web = null;
        }
        validateInvariants();
        markUpdated();
    }
    
    public void cambiarLicencia(LicenciaTipo nuevaLicencia, Precio nuevoPrecio) {
        this.licencia = Objects.requireNonNull(nuevaLicencia, "La licencia no puede ser nula");
        if (nuevaLicencia.isGratuita()) {
            this.precio = new Precio(BigDecimal.ZERO);
        } else {
            if (nuevoPrecio == null || nuevoPrecio.getValue().compareTo(BigDecimal.ZERO) <= 0) {
                throw new ValidationException("Para licencias de pago, el precio debe ser mayor que 0");
            }
            this.precio = nuevoPrecio;
        }
        validateInvariants();
        markUpdated();
    }
    
    public void registrarVersion(VersionAplicacion nuevaVersion) {
        if (nuevaVersion == null) {
            throw new ValidationException("La versión no puede ser nula");
        }
        boolean exists = versiones.stream()
                .anyMatch(v -> v.getNumeroVersion().equals(nuevaVersion.getNumeroVersion()));
        if (exists) {
            throw new ValidationException("Ya existe una versión con el número especificado");
        }
        versiones.add(nuevaVersion);
        markUpdated();
    }
    
    public void activar() {
        if (!datosCompletos()) {
            throw new ValidationException("No se puede activar una aplicación con datos incompletos");
        }
        this.activa = true;
        markUpdated();
    }
    
    public void desactivar() {
        this.activa = false;
        markUpdated();
    }
    
    private boolean datosCompletos() {
        try {
            validateInvariants();
            return true;
        } catch (ValidationException ex) {
            return false;
        }
    }
    
    public AplicacionId getId() {
        return id;
    }
    
    public NombreAplicacion getNombre() {
        return nombre;
    }
    
    public String getProveedor() {
        return proveedor;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }
    
    public String getLenguajeSecundario() {
        return lenguajeSecundario;
    }
    
    public boolean isUsaBaseDatos() {
        return usaBaseDatos;
    }
    
    public boolean isRequiereConexionRed() {
        return requiereConexionRed;
    }
    
    public NumBits getNumBits() {
        return numBits;
    }
    
    public String getSistemaOperativo() {
        return sistemaOperativo;
    }
    
    public String getRequisitosHardware() {
        return requisitosHardware;
    }
    
    public LicenciaTipo getLicencia() {
        return licencia;
    }
    
    public Precio getPrecio() {
        return precio;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public Url getWeb() {
        return web;
    }
    
    public EmailContacto getCorreo() {
        return correo;
    }
    
    public TamanoInstalador getTamanoInstalador() {
        return tamanoInstalador;
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    public List<VersionAplicacion> getVersiones() {
        return Collections.unmodifiableList(versiones);
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}

