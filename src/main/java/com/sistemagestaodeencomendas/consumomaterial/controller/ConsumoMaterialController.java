package com.sistemagestaodeencomendas.consumomaterial.controller;

import com.sistemagestaodeencomendas.consumomaterial.dto.ConsumoMaterialRequestDTO;
import com.sistemagestaodeencomendas.consumomaterial.dto.ConsumoMaterialResponseDTO;
import com.sistemagestaodeencomendas.consumomaterial.service.ConsumoMaterialService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consumos-materiais")
public class ConsumoMaterialController {

    private final ConsumoMaterialService consumoService;

    public ConsumoMaterialController(ConsumoMaterialService consumoService) {
        this.consumoService = consumoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConsumoMaterialResponseDTO cadastrar(
            @Valid @RequestBody ConsumoMaterialRequestDTO dto
    ) {
        return consumoService.cadastrar(dto);
    }

    @GetMapping
    public List<ConsumoMaterialResponseDTO> listarTodos() {
        return consumoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ConsumoMaterialResponseDTO buscarPorId(@PathVariable Long id) {
        return consumoService.buscarPorId(id);
    }
}