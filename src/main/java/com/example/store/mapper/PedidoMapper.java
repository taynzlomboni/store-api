package com.example.store.mapper;

import com.example.store.dto.PedidoDTO;
import com.example.store.model.Cliente;
import com.example.store.model.Pedido;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PedidoMapper {
    private final ItemPedidoMapper itemPedidoMapper;
    
    public PedidoDTO toDTO(Pedido pedido) {
        if (pedido == null) {
            return null;
        }
        return PedidoDTO.builder()
                .id(pedido.getId())
                .clienteId(pedido.getCliente().getId())
                .itens(pedido.getItens() != null ? 
                        pedido.getItens().stream().map(itemPedidoMapper::toDTO).toList() : null)
                .total(pedido.getTotal())
                .status(pedido.getStatus())
                .criadoEm(pedido.getCriadoEm())
                .build();
    }

    public Pedido toEntity(PedidoDTO dto) {
        if (dto == null) {
            return null;
        }
        return Pedido.builder()
                .id(dto.getId())
                .cliente(Cliente.builder().id(dto.getClienteId()).build())
                .itens(dto.getItens() != null ? 
                        dto.getItens().stream().map(itemPedidoMapper::toEntity).toList() : null)
                .total(dto.getTotal())
                .status(dto.getStatus())
                .criadoEm(dto.getCriadoEm())
                .build();
    }
}
