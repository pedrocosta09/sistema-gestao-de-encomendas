package com.sistemagestaodeencomendas.material.repository;

import com.sistemagestaodeencomendas.material.entity.Material;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaterialRepository extends JpaRepository<Material, Long> {
}