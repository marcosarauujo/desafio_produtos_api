package com.desafio.produtos.business.dto.out;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class CategoriaResponseDTO {
    private Long id;
    private String nome;
}
