package com.petshop.care.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PetDto{

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotBlank(message = "Raça é obrigatória")
    private String raca;

    private Integer idade;

    @NotBlank(message = "Espécie é obrigatória")
    private String especie;

    @NotNull(message = "Peso é obrigatório")
    @Positive(message = "Peso deve ser um valor positivo")
    private BigDecimal peso;

    @NotNull(message = "O ID do cliente é obrigatório")
    private Long clienteId;
}