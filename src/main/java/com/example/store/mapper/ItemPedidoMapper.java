package com.example.store.mapper;

import com.example.store.dto.ItemPedidoDTO;
import com.example.store.model.ItemPedido;
import com.example.store.model.Produto;
import org.springframework.stereotype.Component;

@Component
public class ItemPedidoMapper {
    
    public ItemPedidoDTO toDTO(ItemPedido item) {
        if (item == null) {
            return null;
        }
        return ItemPedidoDTO.builder()
                .id(item.getId())
                .produtoId(item.getProduto().getId())
                .quantidade(item.getQuantidade())
                .precoUnitario(item.getPrecoUnitario())
                .build();
    }

    public ItemPedido toEntity(ItemPedidoDTO dto) {
        if (dto == null) {
            return null;
        }
        return ItemPedido.builder()
                .id(dto.getId())
                .produto(Produto.builder().id(dto.getProdutoId()).build())
                .quantidade(dto.getQuantidade())
                .precoUnitario(dto.getPrecoUnitario())
                .build();
    }
}
