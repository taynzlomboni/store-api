package com.example.store.controller;

import com.example.store.model.Pedido;
import com.example.store.model.StatusPedido;
import com.example.store.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@Tag(name = "Pedidos", description = "API para gerenciamento de pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;

    @PostMapping
    @Operation(summary = "Criar novo pedido", description = "Cria um novo pedido no sistema")
    public ResponseEntity<Pedido> criar(@Valid @RequestBody Pedido pedido) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.criar(pedido));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obter pedido por ID", description = "Retorna um pedido específico pelo seu ID")
    public ResponseEntity<Pedido> obterPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.obterPorId(id));
    }

    @GetMapping
    @Operation(summary = "Listar pedidos", description = "Retorna lista de todos os pedidos com opção de filtro por status")
    public ResponseEntity<List<Pedido>> obterTodos(
            @RequestParam(required = false) StatusPedido status) {
        if (status != null) {
            return ResponseEntity.ok(pedidoService.obterPorStatus(status));
        }
        return ResponseEntity.ok(pedidoService.obterTodos());
    }

    @GetMapping("/cliente/{clienteId}")
    @Operation(summary = "Obter pedidos de um cliente", description = "Retorna todos os pedidos associados a um cliente")
    public ResponseEntity<List<Pedido>> obterPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(pedidoService.obterPorCliente(clienteId));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Atualizar status do pedido", description = "Altera o status de um pedido existente")
    public ResponseEntity<Pedido> atualizarStatus(@PathVariable Long id, @RequestParam StatusPedido status) {
        return ResponseEntity.ok(pedidoService.atualizarStatus(id, status));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar pedido", description = "Remove um pedido do sistema")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pedidoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
