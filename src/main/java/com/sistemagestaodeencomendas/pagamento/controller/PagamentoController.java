package com.sistemagestaodeencomendas.pagamento.controller;

import com.sistemagestaodeencomendas.pagamento.dto.PagamentoRequestDTO;
import com.sistemagestaodeencomendas.pagamento.dto.PagamentoResponseDTO;
import com.sistemagestaodeencomendas.pagamento.service.PagamentoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagamentos")
@Validated
public class PagamentoController {

    private final PagamentoService pagamentoService;

    public PagamentoController(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    @PostMapping
    public ResponseEntity<PagamentoResponseDTO> registrar(
            @Valid @RequestBody PagamentoRequestDTO dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pagamentoService.registrar(dto));
    }

    @GetMapping
    public ResponseEntity<List<PagamentoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(pagamentoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagamentoResponseDTO> buscarPorId(
            @PathVariable @Positive Long id
    ) {
        return ResponseEntity.ok(pagamentoService.buscarPorId(id));
    }
}