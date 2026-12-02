
package com.sistemagestaodeencomendas.pedido.controller;

import com.sistemagestaodeencomendas.pedido.dto.PedidoRequestDTO;
import com.sistemagestaodeencomendas.pedido.dto.PedidoResponseDTO;
import com.sistemagestaodeencomendas.pedido.service.PedidoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
@Validated
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> cadastrar(
            @Valid @RequestBody PedidoRequestDTO dados) {

        PedidoResponseDTO resposta = pedidoService.cadastrar(dados);

        URI localizacao = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(resposta.id())
                .toUri();

        return ResponseEntity.created(localizacao).body(resposta);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(pedidoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> buscarPorId(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @PatchMapping("/{id}/aprovar-arte")
    public ResponseEntity<PedidoResponseDTO> aprovarArte(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(pedidoService.aprovarArte(id));
    }

    @PatchMapping("/{id}/confirmar")
    public ResponseEntity<PedidoResponseDTO> confirmarPedido(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(pedidoService.confirmarPedido(id));
    }

    @PatchMapping("/{id}/iniciar-producao")
    public ResponseEntity<PedidoResponseDTO> iniciarProducao(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(pedidoService.iniciarProducao(id));
    }

    @PatchMapping("/{id}/concluir-producao")
    public ResponseEntity<PedidoResponseDTO> concluirProducao(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(pedidoService.concluirProducao(id));
    }

    @PatchMapping("/{id}/pronto-para-entrega")
    public ResponseEntity<PedidoResponseDTO> marcarProntoParaEntrega(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(
                pedidoService.marcarProntoParaEntrega(id));
    }

    @PatchMapping("/{id}/registrar-entrega")
    public ResponseEntity<PedidoResponseDTO> registrarEntrega(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(pedidoService.registrarEntrega(id));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<PedidoResponseDTO> cancelar(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(pedidoService.cancelar(id));
    }
}
