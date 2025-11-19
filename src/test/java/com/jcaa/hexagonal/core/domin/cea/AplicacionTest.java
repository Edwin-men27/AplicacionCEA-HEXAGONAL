package com.jcaa.hexagonal.core.domin.cea;

import com.jcaa.hexagonal.core.domin.exception.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AplicacionTest {
    
    @Test
    void crearAplicacion_requiereConexionSinWeb_lanzaValidationException() {
        assertThrows(ValidationException.class, () ->
                crearAplicacionBase(
                        false,
                        true,
                        "8GB RAM",
                        null
                )
        );
    }
    
    @Test
    void crearAplicacion_usaBaseDatosSinRequisitosHardware_lanzaValidationException() {
        assertThrows(ValidationException.class, () ->
                crearAplicacionBase(
                        true,
                        false,
                        null,
                        "https://example.com"
                )
        );
    }
    
    @Test
    void registrarVersionDuplicada_lanzaValidationException() {
        Aplicacion aplicacion = crearAplicacionBase(
                false,
                false,
                null,
                "https://example.com"
        );
        
        VersionAplicacion v1 = VersionAplicacion.create("1.0", LocalDate.now(), "Inicial");
        aplicacion.registrarVersion(v1);
        
        assertThrows(ValidationException.class, () -> {
            VersionAplicacion vDuplicada = VersionAplicacion.create("1.0", LocalDate.now(), "Duplicada");
            aplicacion.registrarVersion(vDuplicada);
        });
    }
    
    @Test
    void crearAplicacion_conDatosConsistentes_noLanzaExcepcion() {
        assertDoesNotThrow(() ->
                crearAplicacionBase(
                        true,
                        true,
                        "8GB RAM",
                        "https://example.com"
                )
        );
    }
    
    private Aplicacion crearAplicacionBase(
            boolean usaBaseDatos,
            boolean requiereConexionRed,
            String requisitosHardware,
            String webUrl) {
        
        return Aplicacion.create(
                new NombreAplicacion("Aplicacion CEA"),
                "Proveedor X",
                "Categoria Y",
                "Java",
                null,
                usaBaseDatos,
                requiereConexionRed,
                new NumBits(64),
                "Windows",
                requisitosHardware,
                new LicenciaTipo("gratuita"),
                new Precio(BigDecimal.ZERO),
                "Descripcion breve",
                webUrl != null ? new Url(webUrl) : null,
                new EmailContacto("correo@example.com"),
                new TamanoInstalador(BigDecimal.valueOf(100))
        );
    }
}

