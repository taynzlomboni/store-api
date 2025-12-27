package com.example.store.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "RelatorioVendasDTO", description = "DTO para relatório de vendas")
public class RelatorioVendasDTO {
    @Schema(description = "Total de pedidos", example = "150")
    private Long totalPedidos;

    @Schema(description = "Total de clientes", example = "75")
    private Long totalClientes;

    @Schema(description = "Total de produtos", example = "250")
    private Long totalProdutos;

    @Schema(description = "Valor total de vendas", example = "45999.99")
    private BigDecimal totalVendas;

    @Schema(description = "Ticket médio", example = "306.66")
    private BigDecimal ticketMedio;

    @Schema(description = "Número de pedidos pendentes", example = "23")
    private Long pedidosPendentes;

    @Schema(description = "Número de pedidos entregues", example = "98")
    private Long pedidosEntregues;
}
