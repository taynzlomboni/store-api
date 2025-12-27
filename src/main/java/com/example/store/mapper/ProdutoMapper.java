package com.example.store.mapper;

import com.example.store.dto.ProdutoDTO;
import com.example.store.model.Produto;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {
    
    public ProdutoDTO toDTO(Produto produto) {
        if (produto == null) {
            return null;
        }
        return ProdutoDTO.builder()
                .id(produto.getId())
                .nome(produto.getNome())
                .descricao(produto.getDescricao())
                .preco(produto.getPreco())
                .build();
    }

    public Produto toEntity(ProdutoDTO dto) {
        if (dto == null) {
            return null;
        }
        return Produto.builder()
                .id(dto.getId())
                .nome(dto.getNome())
                .descricao(dto.getDescricao())
                .preco(dto.getPreco())
                .build();
    }
}
