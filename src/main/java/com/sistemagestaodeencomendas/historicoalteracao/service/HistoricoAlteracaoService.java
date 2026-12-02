
package com.sistemagestaodeencomendas.historicoalteracao.service;

import com.sistemagestaodeencomendas.funcionario.entity.Funcionario;
import com.sistemagestaodeencomendas.funcionario.repository.FuncionarioRepository;
import com.sistemagestaodeencomendas.historicoalteracao.dto.HistoricoAlteracaoRequestDTO;
import com.sistemagestaodeencomendas.historicoalteracao.dto.HistoricoAlteracaoResponseDTO;
import com.sistemagestaodeencomendas.historicoalteracao.entity.HistoricoAlteracao;
import com.sistemagestaodeencomendas.historicoalteracao.mapper.HistoricoAlteracaoMapper;
import com.sistemagestaodeencomendas.historicoalteracao.repository.HistoricoAlteracaoRepository;
import com.sistemagestaodeencomendas.pedido.entity.Pedido;
import com.sistemagestaodeencomendas.pedido.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HistoricoAlteracaoService {

    private final HistoricoAlteracaoRepository historicoRepository;
    private final PedidoRepository pedidoRepository;
    private final FuncionarioRepository funcionarioRepository;
    private final HistoricoAlteracaoMapper historicoMapper;

    public HistoricoAlteracaoService(
            HistoricoAlteracaoRepository historicoRepository,
            PedidoRepository pedidoRepository,
            FuncionarioRepository funcionarioRepository,
            HistoricoAlteracaoMapper historicoMapper
    ) {
        this.historicoRepository = historicoRepository;
        this.pedidoRepository = pedidoRepository;
        this.funcionarioRepository = funcionarioRepository;
        this.historicoMapper = historicoMapper;
    }

    @Transactional
    public HistoricoAlteracaoResponseDTO registrar(
            HistoricoAlteracaoRequestDTO dto
    ) {
        Pedido pedido = pedidoRepository.findById(dto.pedidoId())
                .orElseThrow(() -> new RuntimeException(
                        "Pedido não encontrado com ID: " + dto.pedidoId()
                ));

        Funcionario funcionario = funcionarioRepository.findById(dto.funcionarioId())
                .orElseThrow(() -> new RuntimeException(
                        "Funcionário não encontrado com ID: " + dto.funcionarioId()
                ));

        HistoricoAlteracao historico = HistoricoAlteracao.registrarAlteracao(
                pedido,
                funcionario,
                dto.descricao()
        );

        return historicoMapper.toResponseDTO(
                historicoRepository.save(historico)
        );
    }

    @Transactional(readOnly = true)
    public List<HistoricoAlteracaoResponseDTO> listarTodos() {
        return historicoRepository.findAll()
                .stream()
                .map(historicoMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public HistoricoAlteracaoResponseDTO buscarPorId(Long id) {
        HistoricoAlteracao historico = historicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Histórico não encontrado com ID: " + id
                ));

        return historicoMapper.toResponseDTO(historico);
    }
}
