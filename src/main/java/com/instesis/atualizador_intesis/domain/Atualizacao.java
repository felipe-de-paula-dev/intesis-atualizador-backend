package com.instesis.atualizador_intesis.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "atualizacao")
public class Atualizacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Date data;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private Boolean hom;

    @Column(nullable = false)
    private Boolean prd;

    @ManyToOne
    @JoinColumn(name = "id_aplicacao")
    private Aplicacao aplicacao;

}
