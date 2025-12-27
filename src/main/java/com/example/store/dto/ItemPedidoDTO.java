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
@Schema(name = "ItemPedidoDTO", description = "DTO para item de pedido")
public class ItemPedidoDTO {
    @Schema(description = "ID do item", example = "1")
    private Long id;

    @Schema(description = "ID do produto", example = "1")
    private Long produtoId;

    @Schema(description = "Quantidade de items", example = "2")
    private Integer quantidade;

    @Schema(description = "Preço unitário", example = "99.99")
    private BigDecimal precoUnitario;
}
