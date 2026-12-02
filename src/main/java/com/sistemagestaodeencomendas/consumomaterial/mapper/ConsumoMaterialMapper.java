package com.sistemagestaodeencomendas.consumomaterial.mapper;

import com.sistemagestaodeencomendas.consumomaterial.dto.ConsumoMaterialResponseDTO;
import com.sistemagestaodeencomendas.consumomaterial.entity.ConsumoMaterial;
import org.springframework.stereotype.Component;

@Component
public class ConsumoMaterialMapper {

    public ConsumoMaterialResponseDTO toResponseDTO(
            ConsumoMaterial consumo
    ) {
        return new ConsumoMaterialResponseDTO(
                consumo.getId(),
                consumo.getItemPedido().getId(),
                consumo.getMaterial().getId(),
                consumo.getMaterial().getNome(),
                consumo.getQuantidadeNecessaria()
        );
    }
}