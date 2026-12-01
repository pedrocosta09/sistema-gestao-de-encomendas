
package com.sistemagestaodeencomendas.pedido.service;

import com.sistemagestaodeencomendas.cliente.entity.Cliente;
import com.sistemagestaodeencomendas.cliente.mapper.ClienteMapper;
import com.sistemagestaodeencomendas.cliente.repository.ClienteRepository;
import com.sistemagestaodeencomendas.itempedido.entity.ItemPedido;
import com.sistemagestaodeencomendas.pedido.dto.ItemPedidoRequestDTO;
import com.sistemagestaodeencomendas.pedido.dto.PedidoRequestDTO;
import com.sistemagestaodeencomendas.pedido.dto.PedidoResponseDTO;
import com.sistemagestaodeencomendas.pedido.entity.Pedido;
import com.sistemagestaodeencomendas.pedido.mapper.PedidoMapper;
import com.sistemagestaodeencomendas.pedido.repository.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final PedidoMapper pedidoMapper;
    private final ClienteMapper clienteMapper;

    public PedidoService(
            PedidoRepository pedidoRepository,
            ClienteRepository clienteRepository,
            PedidoMapper pedidoMapper,
            ClienteMapper clienteMapper) {

        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.pedidoMapper = pedidoMapper;
        this.clienteMapper = clienteMapper;
    }

    @Transactional
    public PedidoResponseDTO cadastrar(PedidoRequestDTO dados) {

        Cliente cliente = obterCliente(dados);

        Pedido pedido = new Pedido(cliente, dados.dataEntrega());

        for (ItemPedidoRequestDTO itemDTO : dados.itens()) {
            ItemPedido item = pedidoMapper.toEntity(itemDTO);
            pedido.adicionarItem(item);
        }

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        return pedidoMapper.toResponseDTO(pedidoSalvo);
    }

    private Cliente obterCliente(PedidoRequestDTO dados) {

        if (dados.clienteId() != null && dados.novoCliente() != null) {
            throw new IllegalArgumentException(
                    "Informe um cliente existente ou um novo cliente, não ambos."
            );
        }

        if (dados.clienteId() != null) {
            return clienteRepository.findById(dados.clienteId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Cliente não encontrado: " + dados.clienteId()));
        }

        if (dados.novoCliente() != null) {
            Cliente cliente = clienteMapper.toEntity(dados.novoCliente());
            return clienteRepository.save(cliente);
        }

        throw new IllegalArgumentException(
                "É necessário informar um cliente."
        );
    }

    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarTodos() {

        List<Pedido> pedidos = pedidoRepository.findAll();

        List<PedidoResponseDTO> pedidosDTO = new ArrayList<>();

        for (Pedido pedido : pedidos) {
            pedidosDTO.add(pedidoMapper.toResponseDTO(pedido));
        }

        return pedidosDTO;
    }

    @Transactional(readOnly = true)
    public PedidoResponseDTO buscarPorId(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Pedido não encontrado: " + id));

        return pedidoMapper.toResponseDTO(pedido);
    }
}
