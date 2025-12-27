package com.example.store.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "clientes", uniqueConstraints = @UniqueConstraint(columnNames = "email", name = "uk_cliente_email"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @jakarta.persistence.Column(length = 150, nullable = false)
    private String nome;

    @Email
    @NotBlank
    @jakarta.persistence.Column(unique = true, length = 150, nullable = false)
    private String email;
}
