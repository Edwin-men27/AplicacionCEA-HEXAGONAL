package com.jcaa.hexagonal.core.domin.cea;

import com.jcaa.hexagonal.core.domin.ValueObject;

import java.util.List;
import java.util.Objects;

public class Url extends ValueObject {
    
    private final String value;
    
    public Url(String value) {
        String normalized = normalize(value);
        if (!normalized.startsWith("http://") && !normalized.startsWith("https://")) {
            throw new IllegalArgumentException("La URL debe comenzar con http:// o https://");
        }
        this.value = normalized;
    }
    
    private static String normalize(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("La URL no puede estar vacía");
        }
        return raw.trim();
    }
    
    public String getValue() {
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
        Url url = (Url) obj;
        return Objects.equals(value, url.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

