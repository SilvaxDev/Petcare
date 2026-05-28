package com.petshop.care.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MedicamentoDto {

    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotBlank(message = "Dosagem é obrigatória")
    private String dosagem;

    @NotNull(message = "Estoque é obrigatório")
    @Positive(message = "Estoque deve ser um valor positivo")
    private Integer estoque;

    @NotNull(message = "Preço é obrigatório")
    @Positive(message = "Preço deve ser um valor positivo")
    private Double preco;

    private String descricao;
}

