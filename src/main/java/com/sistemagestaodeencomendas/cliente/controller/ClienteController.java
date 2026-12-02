
package com.sistemagestaodeencomendas.cliente.controller;

import com.sistemagestaodeencomendas.cliente.dto.ClienteDTO;
import com.sistemagestaodeencomendas.cliente.service.ClienteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> cadastrar(
            @Valid @RequestBody ClienteDTO dto) {

        ClienteDTO cliente = clienteService.cadastrar(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listar() {
        return ResponseEntity.ok(clienteService.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> atualizar(
            @PathVariable @Positive(message = "O identificador deve ser positivo.") Long id,
            @Valid @RequestBody ClienteDTO dto) {

        ClienteDTO cliente = clienteService.atualizar(id, dto);

        return ResponseEntity.ok(cliente);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> buscarPorId(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable @Positive Long id) {

        clienteService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
