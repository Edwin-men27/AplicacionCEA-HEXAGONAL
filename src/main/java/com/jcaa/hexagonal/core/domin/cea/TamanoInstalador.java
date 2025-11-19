package com.jcaa.hexagonal.core.domin.cea;

import com.jcaa.hexagonal.core.domin.ValueObject;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class TamanoInstalador extends ValueObject {
    
    private final BigDecimal value;
    
    public TamanoInstalador(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("El tamaño del instalador no puede ser nulo");
        }
        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El tamaño del instalador debe ser mayor que 0");
        }
        this.value = value;
    }
    
    public static TamanoInstalador of(double value) {
        return new TamanoInstalador(BigDecimal.valueOf(value));
    }
    
    public BigDecimal getValue() {
        return value;
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(value);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TamanoInstalador that = (TamanoInstalador) obj;
        return Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

