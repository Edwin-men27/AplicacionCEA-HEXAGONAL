package com.jcaa.hexagonal.entrypoint.rest.v1;

import com.jcaa.hexagonal.core.service.AplicacionService;
import com.jcaa.hexagonal.core.service.dto.AplicacionDto;
import com.jcaa.hexagonal.entrypoint.rest.v1.dto.AplicacionRequest;
import com.jcaa.hexagonal.entrypoint.rest.v1.dto.AplicacionResponse;
import com.jcaa.hexagonal.entrypoint.rest.v1.dto.AplicacionUpdateRequest;
import com.jcaa.hexagonal.entrypoint.rest.v1.dto.AplicacionVersionRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/aplicaciones")
@Tag(name = "Aplicaciones", description = "Gestión de aplicaciones de software")
@SecurityRequirement(name = "bearerAuth")
public class AplicacionController {
    
    private final AplicacionService aplicacionService;
    
    public AplicacionController(AplicacionService aplicacionService) {
        this.aplicacionService = aplicacionService;
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Registrar aplicación")
    public ResponseEntity<AplicacionResponse> registrarAplicacion(@Valid @RequestBody AplicacionRequest request) {
        AplicacionDto dto = aplicacionService.registrarAplicacion(
                request.getNombre(),
                request.getProveedor(),
                request.getCategoria(),
                request.getLenguajePrincipal(),
                request.getLenguajeSecundario(),
                request.getUsaBaseDatos(),
                request.getRequiereConexionRed(),
                request.getNumBits(),
                request.getSistemaOperativo(),
                request.getRequisitosHardware(),
                request.getLicencia(),
                request.getPrecio(),
                request.getDescripcion(),
                request.getWeb(),
                request.getCorreo(),
                request.getTamanoInstalador()
        );
        return new ResponseEntity<>(toResponse(dto), HttpStatus.CREATED);
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar aplicaciones")
    public ResponseEntity<Page<AplicacionResponse>> listarAplicaciones(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<AplicacionDto> dtos = aplicacionService.listarAplicaciones(pageable);
        Page<AplicacionResponse> response = dtos.map(this::toResponse);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Obtener aplicación por ID")
    public ResponseEntity<AplicacionResponse> obtenerAplicacion(@PathVariable UUID id) {
        AplicacionDto dto = aplicacionService.obtenerAplicacionPorId(id);
        return ResponseEntity.ok(toResponse(dto));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Actualizar aplicación")
    public ResponseEntity<AplicacionResponse> actualizarAplicacion(
            @PathVariable UUID id,
            @Valid @RequestBody AplicacionUpdateRequest request) {
        AplicacionDto dto = aplicacionService.actualizarAplicacion(
                id,
                request.getDescripcion(),
                request.getCategoria(),
                request.getLicencia(),
                request.getPrecio(),
                request.getWeb(),
                request.getRequiereConexionRed(),
                request.getUsaBaseDatos(),
                request.getRequisitosHardware()
        );
        return ResponseEntity.ok(toResponse(dto));
    }
    
    @PostMapping("/{id}/conexion")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Cambiar estado de conexión")
    public ResponseEntity<AplicacionResponse> cambiarEstadoConexion(
            @PathVariable UUID id,
            @RequestParam boolean requiereConexionRed,
            @RequestParam(required = false) String web) {
        AplicacionDto dto = aplicacionService.cambiarEstadoConexion(id, requiereConexionRed, web);
        return ResponseEntity.ok(toResponse(dto));
    }
    
    @PostMapping("/{id}/licencia")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Cambiar licencia")
    public ResponseEntity<AplicacionResponse> cambiarLicencia(
            @PathVariable UUID id,
            @RequestParam String licencia,
            @RequestParam(required = false) java.math.BigDecimal precio) {
        AplicacionDto dto = aplicacionService.cambiarLicencia(id, licencia, precio);
        return ResponseEntity.ok(toResponse(dto));
    }
    
    @PostMapping("/{id}/versiones")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Registrar versión de la aplicación")
    public ResponseEntity<AplicacionResponse> registrarVersion(
            @PathVariable UUID id,
            @Valid @RequestBody AplicacionVersionRequest request) {
        AplicacionDto dto = aplicacionService.registrarVersion(
                id,
                request.getNumeroVersion(),
                request.getFechaPublicacion(),
                request.getCambios()
        );
        return ResponseEntity.ok(toResponse(dto));
    }
    
    @PostMapping("/{id}/activar")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Activar aplicación")
    public ResponseEntity<AplicacionResponse> activarAplicacion(@PathVariable UUID id) {
        AplicacionDto dto = aplicacionService.activarAplicacion(id);
        return ResponseEntity.ok(toResponse(dto));
    }
    
    @PostMapping("/{id}/desactivar")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Desactivar aplicación")
    public ResponseEntity<AplicacionResponse> desactivarAplicacion(@PathVariable UUID id) {
        AplicacionDto dto = aplicacionService.desactivarAplicacion(id);
        return ResponseEntity.ok(toResponse(dto));
    }
    
    @GetMapping("/{id}/compatibilidad")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Validar compatibilidad del sistema")
    public ResponseEntity<Void> validarCompatibilidad(
            @PathVariable UUID id,
            @RequestParam String sistemaOperativo,
            @RequestParam int arquitecturaBits) {
        aplicacionService.validarCompatibilidad(id, sistemaOperativo, arquitecturaBits);
        return ResponseEntity.ok().build();
    }
    
    private AplicacionResponse toResponse(AplicacionDto dto) {
        return AplicacionResponse.builder()
                .id(dto.getId())
                .nombre(dto.getNombre())
                .proveedor(dto.getProveedor())
                .categoria(dto.getCategoria())
                .lenguajePrincipal(dto.getLenguajePrincipal())
                .lenguajeSecundario(dto.getLenguajeSecundario())
                .usaBaseDatos(dto.isUsaBaseDatos())
                .requiereConexionRed(dto.isRequiereConexionRed())
                .numBits(dto.getNumBits())
                .sistemaOperativo(dto.getSistemaOperativo())
                .requisitosHardware(dto.getRequisitosHardware())
                .licencia(dto.getLicencia())
                .precio(dto.getPrecio())
                .descripcion(dto.getDescripcion())
                .web(dto.getWeb())
                .correo(dto.getCorreo())
                .tamanoInstalador(dto.getTamanoInstalador())
                .activa(dto.isActiva())
                .versiones(dto.getVersiones() != null
                        ? dto.getVersiones().stream()
                        .map(v -> AplicacionResponse.VersionAplicacionResponse.builder()
                                .versionId(v.getVersionId())
                                .numeroVersion(v.getNumeroVersion())
                                .fechaPublicacion(v.getFechaPublicacion())
                                .cambios(v.getCambios())
                                .build())
                        .collect(Collectors.toList())
                        : null)
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }
}

