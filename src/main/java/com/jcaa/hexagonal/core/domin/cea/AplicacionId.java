package com.jcaa.hexagonal.core.domin.cea;

import com.jcaa.hexagonal.core.domin.ValueObject;

import java.util.List;
import java.util.UUID;

public class AplicacionId extends ValueObject {
    
    private static final UUID EMPTY_UUID = UUID.fromString("00000000-0000-0000-0000-000000000000");
    
    private final UUID value;
    
    public AplicacionId(UUID value) {
        this.value = requireValid(value);
    }
    
    private static UUID requireValid(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("El ID de la aplicación no puede ser nulo");
        }
        if (EMPTY_UUID.equals(value)) {
            throw new IllegalArgumentException("El ID de la aplicación no puede estar vacío");
        }
        return value;
    }
    
    public static AplicacionId newId() {
        return new AplicacionId(UUID.randomUUID());
    }
    
    public static AplicacionId from(UUID value) {
        return new AplicacionId(value);
    }
    
    public UUID getValue() {
        return value;
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(value);
    }
}

