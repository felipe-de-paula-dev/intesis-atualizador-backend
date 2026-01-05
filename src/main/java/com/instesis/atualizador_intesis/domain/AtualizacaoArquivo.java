package com.instesis.atualizador_intesis.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "atualizacao_arquivo")
public class AtualizacaoArquivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_atualizacao")
    @JsonBackReference
    private Atualizacao atualizacao;

    @ManyToOne
    @JoinColumn(name = "id_arquivo")
    private Arquivo arquivo;

    @Column(nullable = false)
    private Integer tamanho;
}
