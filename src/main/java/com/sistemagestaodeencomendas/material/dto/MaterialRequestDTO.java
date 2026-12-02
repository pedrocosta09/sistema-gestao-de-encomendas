package com.sistemagestaodeencomendas.material.dto;

import com.sistemagestaodeencomendas.material.enums.UnidadeMedida;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record MaterialRequestDTO(

        @NotBlank(message = "O nome do material é obrigatório.")
        String nome,

        @NotNull(message = "A unidade de medida é obrigatória.")
        UnidadeMedida unidadeMedida,

        @NotNull(message = "O custo unitário é obrigatório.")
        @PositiveOrZero(message = "O custo não pode ser negativo.")
        BigDecimal custoUnitario

) {
}