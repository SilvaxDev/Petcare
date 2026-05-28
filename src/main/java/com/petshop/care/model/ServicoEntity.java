package com.petshop.care.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "servicos")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ServicoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoServico tipoServico;
    @Column(nullable = false)
    private double preco;
    @Column(nullable = false)
    private String duracao;

    public enum TipoServico {
        BANHO,
        TOSA,
        VACINACAO,
        VETERINARIO
    }

}
