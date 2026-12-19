package com.desafio.produtos.business.dto.in;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class CategoriaRequestDTO {
    @NotBlank(message = "O nome da categoria é obrigatório")
    private String nome;
}
