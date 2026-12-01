
package com.sistemagestaodeencomendas.pedido.dto;

import com.sistemagestaodeencomendas.cliente.dto.ClienteDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.util.List;

public record PedidoRequestDTO(

        @Positive(message = "O identificador do cliente deve ser positivo.")
        Long clienteId,

        @Valid
        ClienteDTO novoCliente,

        @NotNull(message = "A data de entrega é obrigatória.")
        LocalDate dataEntrega,

        @NotEmpty(message = "O pedido deve possuir pelo menos um item.")
        List<@Valid ItemPedidoRequestDTO> itens

) {
}
