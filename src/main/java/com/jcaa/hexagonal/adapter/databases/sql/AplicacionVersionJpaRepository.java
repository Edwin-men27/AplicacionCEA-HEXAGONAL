package com.jcaa.hexagonal.adapter.databases.sql;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AplicacionVersionJpaRepository extends JpaRepository<AplicacionVersionEntity, UUID> {
    
    List<AplicacionVersionEntity> findByAplicacion_Id(UUID aplicacionId);
}

