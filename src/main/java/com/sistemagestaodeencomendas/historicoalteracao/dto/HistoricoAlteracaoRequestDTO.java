
package com.sistemagestaodeencomendas.historicoalteracao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record HistoricoAlteracaoRequestDTO(

        @NotNull(message = "O ID do pedido é obrigatório.")
        Long pedidoId,

        @NotNull(message = "O ID do funcionário é obrigatório.")
        Long funcionarioId,

        @NotBlank(message = "A descrição da alteração é obrigatória.")
        String descricao

) {}
