package com.jcaa.hexagonal.adapter.databases.sql;

import com.jcaa.hexagonal.adapter.databases.sql.mappers.AplicacionEntityMapper;
import com.jcaa.hexagonal.core.domin.cea.Aplicacion;
import com.jcaa.hexagonal.core.domin.cea.AplicacionId;
import com.jcaa.hexagonal.core.domin.cea.NombreAplicacion;
import com.jcaa.hexagonal.core.port.AplicacionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class AplicacionRepositoryImpl implements AplicacionRepository {
    
    private final AplicacionJpaRepository jpaRepository;
    private final AplicacionVersionJpaRepository versionJpaRepository;
    
    public AplicacionRepositoryImpl(
            AplicacionJpaRepository jpaRepository,
            AplicacionVersionJpaRepository versionJpaRepository) {
        this.jpaRepository = jpaRepository;
        this.versionJpaRepository = versionJpaRepository;
    }
    
    @Override
    @Transactional
    public Aplicacion save(Aplicacion aplicacion) {
        AplicacionEntity entity = AplicacionEntityMapper.toEntity(aplicacion);
        
        AplicacionEntity saved = jpaRepository.save(entity);
        
        versionJpaRepository.deleteAll(
                versionJpaRepository.findByAplicacion_Id(saved.getId())
        );
        List<AplicacionVersionEntity> versionEntities =
                AplicacionEntityMapper.toVersionEntities(aplicacion, saved);
        versionJpaRepository.saveAll(versionEntities);
        
        List<AplicacionVersionEntity> storedVersions =
                versionJpaRepository.findByAplicacion_Id(saved.getId());
        
        return AplicacionEntityMapper.toDomain(saved, storedVersions);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Aplicacion> findById(AplicacionId id) {
        UUID raw = id.getValue();
        return jpaRepository.findById(raw)
                .map(entity -> {
                    List<AplicacionVersionEntity> versions =
                            versionJpaRepository.findByAplicacion_Id(entity.getId());
                    return AplicacionEntityMapper.toDomain(entity, versions);
                });
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Aplicacion> findByNombre(NombreAplicacion nombre) {
        return jpaRepository.findByNombre(nombre.getValue())
                .map(entity -> {
                    List<AplicacionVersionEntity> versions =
                            versionJpaRepository.findByAplicacion_Id(entity.getId());
                    return AplicacionEntityMapper.toDomain(entity, versions);
                });
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Aplicacion> findAll() {
        return jpaRepository.findAll().stream()
                .map(entity -> {
                    List<AplicacionVersionEntity> versions =
                            versionJpaRepository.findByAplicacion_Id(entity.getId());
                    return AplicacionEntityMapper.toDomain(entity, versions);
                })
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<Aplicacion> findAll(Pageable pageable) {
        Page<AplicacionEntity> page = jpaRepository.findAll(pageable);
        return page.map(entity -> {
            List<AplicacionVersionEntity> versions =
                    versionJpaRepository.findByAplicacion_Id(entity.getId());
            return AplicacionEntityMapper.toDomain(entity, versions);
        });
    }
    
    @Override
    public void delete(AplicacionId id) {
        UUID raw = id.getValue();
        versionJpaRepository.deleteAll(versionJpaRepository.findByAplicacion_Id(raw));
        jpaRepository.deleteById(raw);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByNombre(NombreAplicacion nombre) {
        return jpaRepository.existsByNombre(nombre.getValue());
    }
}

