
package com.sistemagestaodeencomendas.funcionario.service;

import com.sistemagestaodeencomendas.funcionario.entity.Funcionario;
import com.sistemagestaodeencomendas.funcionario.entity.dto.FuncionarioDTO;
import com.sistemagestaodeencomendas.funcionario.exception.CpfDuplicadoException;
import com.sistemagestaodeencomendas.funcionario.exception.FuncionarioNaoEncontradoException;
import com.sistemagestaodeencomendas.funcionario.repository.FuncionarioRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Funcionario salvar(FuncionarioDTO dto) {

        String cpf = dto.cpf().trim();

        if (repository.existsByCpf(cpf)) {
            throw new CpfDuplicadoException(
                    "Já existe um funcionário cadastrado com este CPF."
            );
        }

        Funcionario funcionario = new Funcionario(
                dto.nome(),
                cpf,
                dto.cargo()
        );

        return repository.save(funcionario);
    }

    @Transactional(readOnly = true)
    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Funcionario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new FuncionarioNaoEncontradoException(
                                "Funcionário não encontrado com o ID: " + id
                        )
                );
    }

    @Transactional
    public void excluir(Long id) {
        Funcionario funcionario = buscarPorId(id);
        repository.delete(funcionario);
    }

    @Transactional
    public Funcionario atualizar(Long id, FuncionarioDTO dto) {

        Funcionario funcionario = buscarPorId(id);

        String cpf = dto.cpf().trim();

        if (repository.existsByCpfAndIdNot(cpf, id)) {
            throw new CpfDuplicadoException(
                    "Este CPF já está cadastrado para outro funcionário."
            );
        }

        funcionario.atualizarContato(
                dto.nome(),
                cpf
        );

        funcionario.alterarCargo(dto.cargo());

        return repository.save(funcionario);
    }
}
