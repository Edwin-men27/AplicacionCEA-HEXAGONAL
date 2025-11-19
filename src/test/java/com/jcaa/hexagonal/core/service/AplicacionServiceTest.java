package com.jcaa.hexagonal.core.service;

import com.jcaa.hexagonal.core.domin.exception.ValidationException;
import com.jcaa.hexagonal.core.port.AplicacionRepository;
import com.jcaa.hexagonal.core.service.dto.AplicacionDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AplicacionServiceTest {
    
    private AplicacionRepository aplicacionRepository;
    private AplicacionService aplicacionService;
    
    @BeforeEach
    void setUp() {
        aplicacionRepository = mock(AplicacionRepository.class);
        aplicacionService = new AplicacionService(aplicacionRepository);
    }
    
    @Test
    void registrarAplicacion_gratuita_debeTenerPrecioCero() {
        when(aplicacionRepository.existsByNombre(ArgumentMatchers.any())).thenReturn(false);
        when(aplicacionRepository.save(ArgumentMatchers.any())).thenAnswer(invocation -> invocation.getArgument(0));
        
        AplicacionDto dto = aplicacionService.registrarAplicacion(
                "Mi App",
                "Proveedor",
                "Categoria",
                "Java",
                null,
                false,
                false,
                64,
                "Windows",
                null,
                "gratuita",
                BigDecimal.ZERO,
                "Descripcion",
                null,
                "correo@example.com",
                BigDecimal.valueOf(100)
        );
        
        assertNotNull(dto);
        assertEquals(BigDecimal.ZERO, dto.getPrecio());
    }
    
    @Test
    void registrarAplicacion_gratuita_conPrecioMayorQueCero_lanzaExcepcion() {
        when(aplicacionRepository.existsByNombre(ArgumentMatchers.any())).thenReturn(false);
        when(aplicacionRepository.save(ArgumentMatchers.any())).thenAnswer(invocation -> invocation.getArgument(0));
        
        assertThrows(ValidationException.class, () ->
                aplicacionService.registrarAplicacion(
                        "Mi App 2",
                        "Proveedor",
                        "Categoria",
                        "Java",
                        null,
                        false,
                        false,
                        64,
                        "Windows",
                        null,
                        "gratuita",
                        BigDecimal.TEN,
                        "Descripcion",
                        null,
                        "correo@example.com",
                        BigDecimal.valueOf(100)
                )
        );
    }
}

