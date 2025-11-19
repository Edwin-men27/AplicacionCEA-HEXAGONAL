package com.jcaa.hexagonal.core.domin.cea;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LicenciaTipoTest {
    
    @Test
    void creaLicenciaGratuita_normalizaYMarcaComoGratuita() {
        LicenciaTipo licencia = new LicenciaTipo("  GRATUITA  ");
        
        assertEquals("gratuita", licencia.getValue());
        assertTrue(licencia.isGratuita());
    }
    
    @Test
    void creaLicenciaInvalida_lanzaIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new LicenciaTipo("demo"));
        assertThrows(IllegalArgumentException.class, () -> new LicenciaTipo(" "));
        assertThrows(IllegalArgumentException.class, () -> new LicenciaTipo(null));
    }
}

