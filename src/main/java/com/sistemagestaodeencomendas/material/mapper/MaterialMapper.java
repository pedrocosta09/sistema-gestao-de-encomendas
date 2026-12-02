package com.sistemagestaodeencomendas.material.mapper;

import com.sistemagestaodeencomendas.material.dto.MaterialResponseDTO;
import com.sistemagestaodeencomendas.material.entity.Material;
import org.springframework.stereotype.Component;

@Component
public class MaterialMapper {

    public MaterialResponseDTO toResponseDTO(Material material) {
        return new MaterialResponseDTO(
                material.getId(),
                material.getNome(),
                material.getUnidadeMedida(),
                material.getQuantidadeEstoque(),
                material.getCustoUnitario()
        );
    }
}