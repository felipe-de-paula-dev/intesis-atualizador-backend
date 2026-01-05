package com.instesis.atualizador_intesis.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "atualizacao_empresa")
public class AtualizacaoEmpresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_atualizacao")
    @JsonBackReference
    private Atualizacao atualizacao;

    @ManyToOne
    @JoinColumn(name = "id_empresa")
    private Empresa empresa;
}
