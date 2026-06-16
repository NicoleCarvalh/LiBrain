package com.librain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data

@NoArgsConstructor
@AllArgsConstructor

@Builder

public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;
    private String capaUrl;
    @Column(nullable = false)
    private String autor;
    private String descricao;

    @Column(nullable = false)
    private Integer quantidade;
    private Integer anoLancamento;

    @Column(nullable = false)
    private Boolean disponivel;
}
