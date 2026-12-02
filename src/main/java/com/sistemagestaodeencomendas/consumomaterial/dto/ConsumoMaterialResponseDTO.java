package com.sistemagestaodeencomendas.consumomaterial.dto;

import java.math.BigDecimal;

public record ConsumoMaterialResponseDTO(
        Long id,
        Long itemPedidoId,
        Long materialId,
        String nomeMaterial,
        BigDecimal quantidadeNecessaria
) {
}