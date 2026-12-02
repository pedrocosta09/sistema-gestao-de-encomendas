
package com.sistemagestaodeencomendas.historicoalteracao.dto;

import java.time.LocalDateTime;

public record HistoricoAlteracaoResponseDTO(
        Long id,
        Long pedidoId,
        Long funcionarioId,
        String descricao,
        LocalDateTime dataAlteracao
) {}
