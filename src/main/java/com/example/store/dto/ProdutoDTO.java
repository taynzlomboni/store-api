package com.example.store.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "ProdutoDTO", description = "DTO para produto")
public class ProdutoDTO {
    @Schema(description = "ID do produto", example = "1")
    private Long id;

    @NotBlank(message = "Nome não pode estar vazio")
    @Schema(description = "Nome do produto", example = "Notebook")
    private String nome;

    @Schema(description = "Descrição do produto", example = "Notebook de alta performance")
    private String descricao;

    @PositiveOrZero(message = "Preço deve ser maior ou igual a zero")
    @Schema(description = "Preço do produto", example = "2999.99")
    private Double preco;
}
