package com.sistemagestaodeencomendas.material.controller;

import com.sistemagestaodeencomendas.material.dto.MaterialRequestDTO;
import com.sistemagestaodeencomendas.material.dto.MaterialResponseDTO;
import com.sistemagestaodeencomendas.material.dto.MovimentacaoEstoqueDTO;
import com.sistemagestaodeencomendas.material.service.MaterialService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/materiais")
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaterialResponseDTO cadastrar(
            @Valid @RequestBody MaterialRequestDTO dto
    ) {
        return materialService.cadastrar(dto);
    }

    @GetMapping
    public List<MaterialResponseDTO> listarTodos() {
        return materialService.listarTodos();
    }

    @GetMapping("/{id}")
    public MaterialResponseDTO buscarPorId(@PathVariable Long id) {
        return materialService.buscarPorId(id);
    }

    @PatchMapping("/{id}/entrada")
    public MaterialResponseDTO registrarEntrada(
            @PathVariable Long id,
            @Valid @RequestBody MovimentacaoEstoqueDTO dto
    ) {
        return materialService.registrarEntrada(id, dto);
    }

    @PatchMapping("/{id}/saida")
    public MaterialResponseDTO registrarSaida(
            @PathVariable Long id,
            @Valid @RequestBody MovimentacaoEstoqueDTO dto
    ) {
        return materialService.registrarSaida(id, dto);
    }
}