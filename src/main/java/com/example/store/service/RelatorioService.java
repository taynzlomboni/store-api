package com.example.store.service;

import com.example.store.dto.RelatorioVendasDTO;
import com.example.store.model.Pedido;
import com.example.store.model.StatusPedido;
import com.example.store.repository.ClienteRepository;
import com.example.store.repository.PedidoRepository;
import com.example.store.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
@Slf4j
@RequiredArgsConstructor
public class RelatorioService {
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public RelatorioVendasDTO gerarRelatorioVendas(LocalDate dataInicio, LocalDate dataFim) {
        log.info("Gerando relatório de vendas de {} a {}", dataInicio, dataFim);
        
        List<Pedido> pedidos = pedidoRepository.findAll();
        
        long totalPedidos = pedidos.size();
        long totalClientes = clienteRepository.count();
        long totalProdutos = produtoRepository.count();
        
        BigDecimal totalVendas = pedidos.stream()
                .filter(p -> p.getTotal() != null)
                .map(Pedido::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal ticketMedio = totalPedidos > 0 ? 
                totalVendas.divide(BigDecimal.valueOf(totalPedidos), 2, java.math.RoundingMode.HALF_UP) :
                BigDecimal.ZERO;
        
        long pedidosPendentes = pedidos.stream()
                .filter(p -> p.getStatus() == StatusPedido.PENDENTE)
                .count();
        
        long pedidosEntregues = pedidos.stream()
                .filter(p -> p.getStatus() == StatusPedido.ENTREGUE)
                .count();
        
        return RelatorioVendasDTO.builder()
                .totalPedidos(totalPedidos)
                .totalClientes(totalClientes)
                .totalProdutos(totalProdutos)
                .totalVendas(totalVendas)
                .ticketMedio(ticketMedio)
                .pedidosPendentes(pedidosPendentes)
                .pedidosEntregues(pedidosEntregues)
                .build();
    }
}
