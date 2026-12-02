
package com.sistemagestaodeencomendas.funcionario.controller;

import com.sistemagestaodeencomendas.funcionario.entity.Funcionario;
import com.sistemagestaodeencomendas.funcionario.entity.dto.FuncionarioDTO;
import com.sistemagestaodeencomendas.funcionario.service.FuncionarioService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    private final FuncionarioService service;

    public FuncionarioController(FuncionarioService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Funcionario cadastrar(
            @RequestBody @Valid FuncionarioDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Funcionario> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Funcionario buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

    @PutMapping("/{id}")
    public Funcionario atualizar(
            @PathVariable Long id,
            @RequestBody @Valid FuncionarioDTO dto) {
        return service.atualizar(id, dto);
    }
}
