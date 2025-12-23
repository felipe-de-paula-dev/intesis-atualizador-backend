package com.instesis.atualizador_intesis.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "arquivo")
public class Arquivo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer id;

    private String nome;

    private String extensao;

    @Column(name = "link_hom")
    private String linkHom;

    @Column(name = "link_prd")
    private String linkPrd;

    @Column(name = "local_path")
    private String localPath;

    @ManyToOne
    @JoinColumn(name = "id_aplicacao")
    private Aplicacao aplicacao;

}
