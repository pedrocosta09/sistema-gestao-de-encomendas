package com.sistemagestaodeencomendas.consumomaterial.repository;

import com.sistemagestaodeencomendas.consumomaterial.entity.ConsumoMaterial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsumoMaterialRepository
        extends JpaRepository<ConsumoMaterial, Long> {
}