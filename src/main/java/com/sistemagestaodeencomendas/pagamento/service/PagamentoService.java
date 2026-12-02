package com.sistemagestaodeencomendas.pagamento.service;

import com.sistemagestaodeencomendas.pagamento.dto.PagamentoRequestDTO;
import com.sistemagestaodeencomendas.pagamento.dto.PagamentoResponseDTO;
import com.sistemagestaodeencomendas.pagamento.entity.Pagamento;
import com.sistemagestaodeencomendas.pagamento.mapper.PagamentoMapper;
import com.sistemagestaodeencomendas.pagamento.repository.PagamentoRepository;
import com.sistemagestaodeencomendas.pedido.entity.Pedido;
import com.sistemagestaodeencomendas.pedido.repository.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final PedidoRepository pedidoRepository;
    private final PagamentoMapper pagamentoMapper;

    public PagamentoService(
            PagamentoRepository pagamentoRepository,
            PedidoRepository pedidoRepository,
            PagamentoMapper pagamentoMapper
    ) {
        this.pagamentoRepository = pagamentoRepository;
        this.pedidoRepository = pedidoRepository;
        this.pagamentoMapper = pagamentoMapper;
    }

    @Transactional
    public PagamentoResponseDTO registrar(PagamentoRequestDTO dto) {

        Pedido pedido = pedidoRepository.findById(dto.pedidoId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Pedido não encontrado."
                ));

        Pagamento pagamento = new Pagamento(
                dto.valor(),
                dto.formaPagamento()
        );

        pagamento.vincularPedido(pedido);
        pagamento.registrarPagamento();

        Pagamento salvo = pagamentoRepository.save(pagamento);

        return pagamentoMapper.toResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<PagamentoResponseDTO> listarTodos() {
        return pagamentoRepository.findAll()
                .stream()
                .map(pagamentoMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public PagamentoResponseDTO buscarPorId(Long id) {
        Pagamento pagamento = pagamentoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Pagamento não encontrado."
                ));

        return pagamentoMapper.toResponseDTO(pagamento);
    }
}