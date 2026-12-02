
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
import java.util.function.Consumer;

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
        return pedidoMapper.toResponseDTO(obterPedido(id));
    }

    @Transactional
    public PedidoResponseDTO aprovarArte(Long id) {
        return executarAcao(id, Pedido::aprovarArte);
    }

    @Transactional
    public PedidoResponseDTO confirmarPedido(Long id) {
        return executarAcao(id, Pedido::confirmarPedido);
    }

    @Transactional
    public PedidoResponseDTO iniciarProducao(Long id) {
        return executarAcao(id, Pedido::iniciarProducao);
    }

    @Transactional
    public PedidoResponseDTO concluirProducao(Long id) {
        return executarAcao(id, Pedido::concluirProducao);
    }

    @Transactional
    public PedidoResponseDTO marcarProntoParaEntrega(Long id) {
        return executarAcao(id, Pedido::marcarProntoParaEntrega);
    }

    @Transactional
    public PedidoResponseDTO registrarEntrega(Long id) {
        return executarAcao(id, Pedido::registrarEntrega);
    }

    @Transactional
    public PedidoResponseDTO cancelar(Long id) {
        return executarAcao(id, Pedido::cancelar);
    }

    private PedidoResponseDTO executarAcao(
            Long id, Consumer<Pedido> acao) {

        Pedido pedido = obterPedido(id);

        acao.accept(pedido);

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        return pedidoMapper.toResponseDTO(pedidoSalvo);
    }

    private Pedido obterPedido(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Pedido não encontrado: " + id));
    }
}
