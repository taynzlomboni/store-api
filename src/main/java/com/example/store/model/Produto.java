package com.example.store.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Entity
@Table(name = "produtos", indexes = @Index(name = "idx_produto_nome", columnList = "nome"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @jakarta.persistence.Column(length = 200, nullable = false)
    private String nome;

    @jakarta.persistence.Column(length = 1000)
    private String descricao;

    @PositiveOrZero
    @jakarta.persistence.Column(precision = 10, scale = 2)
    private Double preco;
}
