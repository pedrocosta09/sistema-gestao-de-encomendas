package com.sistemagestaodeencomendas.pagamento.dto;

import com.sistemagestaodeencomendas.pagamento.enums.FormaPagamento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagamentoResponseDTO(
        Long id,
        Long pedidoId,
        BigDecimal valor,
        LocalDateTime dataPagamento,
        FormaPagamento formaPagamento,
        boolean estornado
) {
}