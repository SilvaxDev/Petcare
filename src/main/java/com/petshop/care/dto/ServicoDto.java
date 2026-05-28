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
public class ServicoDto {

    private Long id;

    @NotBlank(message = "Tipo de serviço é obrigatório")
    private String tipoServico;

    @NotNull(message = "Preço é obrigatório")
    @Positive(message = "Preço deve ser um valor positivo")
    private Double preco;

    @NotBlank(message = "Duração é obrigatória")
    private String duracao;
}

