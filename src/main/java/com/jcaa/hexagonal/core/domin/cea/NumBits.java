package com.jcaa.hexagonal.core.domin.cea;

import com.jcaa.hexagonal.core.domin.ValueObject;

import java.util.List;

public class NumBits extends ValueObject {
    
    private final int value;
    
    public NumBits(int value) {
        if (value != 32 && value != 64) {
            throw new IllegalArgumentException("El número de bits solo puede ser 32 o 64");
        }
        this.value = value;
    }
    
    public int getValue() {
        return value;
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(value);
    }
}

