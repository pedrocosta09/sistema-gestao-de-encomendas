package com.sistemagestaodeencomendas.pagamento.mapper;

import com.sistemagestaodeencomendas.pagamento.dto.PagamentoResponseDTO;
import com.sistemagestaodeencomendas.pagamento.entity.Pagamento;
import org.springframework.stereotype.Component;

@Component
public class PagamentoMapper {

    public PagamentoResponseDTO toResponseDTO(Pagamento pagamento) {
        return new PagamentoResponseDTO(
                pagamento.getId(),
                pagamento.getPedido().getId(),
                pagamento.getValor(),
                pagamento.getDataPagamento(),
                pagamento.getFormaPagamento(),
                pagamento.isEstornado()
        );
    }
}