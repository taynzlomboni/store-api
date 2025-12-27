package com.example.store.dto;

import com.example.store.model.StatusPedido;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "PedidoDTO", description = "DTO para pedido")
public class PedidoDTO {
    @Schema(description = "ID do pedido", example = "1")
    private Long id;

    @Schema(description = "ID do cliente", example = "1")
    private Long clienteId;

    @Schema(description = "Itens do pedido")
    private List<ItemPedidoDTO> itens;

    @Schema(description = "Total do pedido", example = "199.98")
    private BigDecimal total;

    @Schema(description = "Status do pedido", example = "PENDENTE")
    private StatusPedido status;

    @Schema(description = "Data de criação", example = "2025-12-26T10:30:00-03:00")
    private OffsetDateTime criadoEm;
}
