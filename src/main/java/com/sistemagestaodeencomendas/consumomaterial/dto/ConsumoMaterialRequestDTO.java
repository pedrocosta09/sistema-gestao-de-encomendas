package com.sistemagestaodeencomendas.consumomaterial.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ConsumoMaterialRequestDTO(

        @NotNull(message = "O ID do item do pedido é obrigatório.")
        Long itemPedidoId,

        @NotNull(message = "O ID do material é obrigatório.")
        Long materialId,

        @NotNull(message = "A quantidade necessária é obrigatória.")
        @Positive(message = "A quantidade deve ser maior que zero.")
        BigDecimal quantidadeNecessaria

) {
}