package com.example.store.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "ClienteDTO", description = "DTO para cliente")
public class ClienteDTO {
    @Schema(description = "ID do cliente", example = "1")
    private Long id;

    @NotBlank(message = "Nome não pode estar vazio")
    @Schema(description = "Nome do cliente", example = "João Silva")
    private String nome;

    @Email(message = "Email deve ser válido")
    @NotBlank(message = "Email não pode estar vazio")
    @Schema(description = "Email do cliente", example = "joao@example.com")
    private String email;
}
