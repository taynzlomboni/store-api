package com.example.store.service;

import com.example.store.exception.RecursoNaoEncontradoException;
import com.example.store.model.Pedido;
import com.example.store.model.StatusPedido;
import com.example.store.model.ItemPedido;
import com.example.store.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    public Pedido criar(Pedido pedido) {
        pedido.setCriadoEm(OffsetDateTime.now());
        pedido.setStatus(StatusPedido.PENDENTE);
        calcularTotal(pedido);
        
        log.info("Criando novo pedido para cliente: {}", pedido.getCliente().getId());
        return pedidoRepository.save(pedido);
    }

    public Pedido obterPorId(Long id) {
        log.info("Obtendo pedido com id: {}", id);
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado com id: " + id));
    }

    public List<Pedido> obterTodos() {
        log.info("Obtendo todos os pedidos");
        return pedidoRepository.findAll();
    }

    public List<Pedido> obterPorCliente(Long clienteId) {
        log.info("Obtendo pedidos do cliente: {}", clienteId);
        return pedidoRepository.findByClienteId(clienteId);
    }

    public List<Pedido> obterPorStatus(StatusPedido status) {
        log.info("Obtendo pedidos com status: {}", status);
        return pedidoRepository.findByStatus(status);
    }

    public Pedido atualizarStatus(Long id, StatusPedido novoStatus) {
        Pedido pedido = obterPorId(id);
        pedido.setStatus(novoStatus);
        log.info("Atualizando status do pedido {} para: {}", id, novoStatus);
        return pedidoRepository.save(pedido);
    }

    public void deletar(Long id) {
        obterPorId(id);
        log.info("Deletando pedido: {}", id);
        pedidoRepository.deleteById(id);
    }

    private void calcularTotal(Pedido pedido) {
        if (pedido.getItens() != null && !pedido.getItens().isEmpty()) {
            BigDecimal total = pedido.getItens().stream()
                    .map(item -> item.getPrecoUnitario().multiply(BigDecimal.valueOf(item.getQuantidade())))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            pedido.setTotal(total);
        } else {
            pedido.setTotal(BigDecimal.ZERO);
        }
    }
}
