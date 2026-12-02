
package com.sistemagestaodeencomendas.historicoalteracao.controller;

import com.sistemagestaodeencomendas.historicoalteracao.dto.HistoricoAlteracaoRequestDTO;
import com.sistemagestaodeencomendas.historicoalteracao.dto.HistoricoAlteracaoResponseDTO;
import com.sistemagestaodeencomendas.historicoalteracao.service.HistoricoAlteracaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historico-alteracoes")
public class HistoricoAlteracaoController {

    private final HistoricoAlteracaoService historicoService;

    public HistoricoAlteracaoController(
            HistoricoAlteracaoService historicoService
    ) {
        this.historicoService = historicoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HistoricoAlteracaoResponseDTO registrar(
            @Valid @RequestBody HistoricoAlteracaoRequestDTO dto
    ) {
        return historicoService.registrar(dto);
    }

    @GetMapping
    public List<HistoricoAlteracaoResponseDTO> listarTodos() {
        return historicoService.listarTodos();
    }

    @GetMapping("/{id}")
    public HistoricoAlteracaoResponseDTO buscarPorId(
            @PathVariable Long id
    ) {
        return historicoService.buscarPorId(id);
    }
}
