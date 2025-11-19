package com.jcaa.hexagonal.core.domin.cea;

import com.jcaa.hexagonal.core.domin.ValueObject;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public class LicenciaTipo extends ValueObject {
    
    private static final Set<String> TIPOS_PERMITIDOS = Set.of(
            "gratuita",
            "pago",
            "opensource",
            "empresarial"
    );
    
    private final String value;
    
    public LicenciaTipo(String value) {
        String normalized = normalize(value);
        if (!TIPOS_PERMITIDOS.contains(normalized)) {
            throw new IllegalArgumentException("Tipo de licencia no válido: " + value);
        }
        this.value = normalized;
    }
    
    private static String normalize(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de licencia no puede estar vacío");
        }
        return raw.trim().toLowerCase(Locale.ROOT);
    }
    
    public String getValue() {
        return value;
    }
    
    public boolean isGratuita() {
        return "gratuita".equals(value);
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(value);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LicenciaTipo that = (LicenciaTipo) obj;
        return Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

