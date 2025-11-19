package com.jcaa.hexagonal.core.port;

import com.jcaa.hexagonal.core.domin.cea.Aplicacion;
import com.jcaa.hexagonal.core.domin.cea.AplicacionId;
import com.jcaa.hexagonal.core.domin.cea.NombreAplicacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface AplicacionRepository {
    
    Aplicacion save(Aplicacion aplicacion);
    
    Optional<Aplicacion> findById(AplicacionId id);
    
    Optional<Aplicacion> findByNombre(NombreAplicacion nombre);
    
    List<Aplicacion> findAll();
    
    Page<Aplicacion> findAll(Pageable pageable);
    
    void delete(AplicacionId id);
    
    boolean existsByNombre(NombreAplicacion nombre);
}

