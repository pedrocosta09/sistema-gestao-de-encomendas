package com.sistemagestaodeencomendas.material.dto;

import com.sistemagestaodeencomendas.material.enums.UnidadeMedida;

import java.math.BigDecimal;

public record MaterialResponseDTO(
        Long id,
        String nome,
        UnidadeMedida unidadeMedida,
        BigDecimal quantidadeEstoque,
        BigDecimal custoUnitario
) {
}