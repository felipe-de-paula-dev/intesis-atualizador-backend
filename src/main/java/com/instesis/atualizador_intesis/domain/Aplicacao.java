package com.instesis.atualizador_intesis.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "aplicacao")
public class Aplicacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String arquivo_dir;
}
