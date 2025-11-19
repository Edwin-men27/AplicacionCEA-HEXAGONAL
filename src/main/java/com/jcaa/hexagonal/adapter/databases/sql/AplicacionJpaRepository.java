package com.jcaa.hexagonal.adapter.databases.sql;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AplicacionJpaRepository extends JpaRepository<AplicacionEntity, UUID> {
    
    Optional<AplicacionEntity> findByNombre(String nombre);
    
    boolean existsByNombre(String nombre);
}

