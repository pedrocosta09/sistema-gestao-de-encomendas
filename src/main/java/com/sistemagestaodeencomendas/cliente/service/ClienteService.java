package com.sistemagestaodeencomendas.cliente.service;

import com.sistemagestaodeencomendas.cliente.dto.ClienteDTO;
import com.sistemagestaodeencomendas.cliente.entity.Cliente;
import com.sistemagestaodeencomendas.cliente.mapper.ClienteMapper;
import com.sistemagestaodeencomendas.cliente.repository.ClienteRepository;
import com.sistemagestaodeencomendas.pedido.repository.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private final PedidoRepository pedidoRepository;

    public ClienteService(
            ClienteRepository clienteRepository,
            ClienteMapper clienteMapper,
            PedidoRepository pedidoRepository) {

        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
        this.pedidoRepository = pedidoRepository;
    }

    @Transactional
    public ClienteDTO cadastrar(ClienteDTO dto) {

        Cliente cliente = clienteMapper.toEntity(dto);

        if (clienteRepository.existsByCpf(cliente.getCpf())) {
            throw new IllegalStateException(
                    "Já existe um cliente cadastrado com esse CPF."
            );
        }

        Cliente clienteSalvo = clienteRepository.save(cliente);

        return clienteMapper.toDTO(clienteSalvo);
    }

    public List<ClienteDTO> listar() {

        List<Cliente> clientes = clienteRepository.findAll();

        List<ClienteDTO> clientesDTO = new ArrayList<>();

        for (Cliente cliente : clientes) {
            clientesDTO.add(clienteMapper.toDTO(cliente));
        }

        return clientesDTO;
    }

    @Transactional
    public ClienteDTO atualizar(Long id, ClienteDTO dto) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente não encontrado: " + id));

        if (clienteRepository.existsByCpfAndIdNot(dto.cpf().trim(), id)) {
            throw new IllegalStateException(
                    "Esse CPF já pertence a outro cliente."
            );
        }

        cliente.atualizarContato(dto.nome(), dto.cpf());

        cliente.atualizarEmail(dto.email());

        Cliente clienteAtualizado = clienteRepository.save(cliente);

        return clienteMapper.toDTO(clienteAtualizado);
    }

    public ClienteDTO buscarPorId(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente não encontrado: " + id));

        return clienteMapper.toDTO(cliente);
    }

    @Transactional
    public void excluir(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente não encontrado: " + id));

        if (pedidoRepository.existsByCliente_Id(id)) {
            throw new IllegalStateException(
                    "Não é possível excluir um cliente que possui pedidos vinculados."
            );
        }

        clienteRepository.delete(cliente);
    }
}