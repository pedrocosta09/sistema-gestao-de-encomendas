package com.sistemagestaodeencomendas.pagamento.dto;

import com.sistemagestaodeencomendas.pagamento.enums.FormaPagamento;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PagamentoRequestDTO(

        @NotNull(message = "O ID do pedido é obrigatório.")
        @Positive(message = "O ID do pedido deve ser positivo.")
        Long pedidoId,

        @NotNull(message = "O valor do pagamento é obrigatório.")
        @Positive(message = "O valor deve ser maior que zero.")
        BigDecimal valor,

        @NotNull(message = "A forma de pagamento é obrigatória.")
        FormaPagamento formaPagamento

) {
}