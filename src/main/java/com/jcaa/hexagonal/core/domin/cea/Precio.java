package com.jcaa.hexagonal.core.domin.cea;

import com.jcaa.hexagonal.core.domin.ValueObject;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class Precio extends ValueObject {
    
    private final BigDecimal value;
    
    public Precio(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("El precio no puede ser nulo");
        }
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.value = value;
    }
    
    public static Precio of(double value) {
        return new Precio(BigDecimal.valueOf(value));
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
        Precio precio = (Precio) obj;
        return Objects.equals(value, precio.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

