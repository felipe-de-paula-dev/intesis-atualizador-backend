package com.instesis.atualizador_intesis.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.time.LocalDateTime;

@CrossOrigin(origins = "*")
@Entity
@Table(name = "empresa")
@Data
public class Empresa{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "razaosocial")
    private String razaoSocial;

    @Column(name = "nomefantasia")
    private String nomeFantasia;

    private String cnpj;

    @Column(name = "datacad")
    private LocalDateTime dataCad;

    @Column(name = "codseguranca")
    private String codSeguranca;

    private String serial;

    @Column(name = "dataimportacao")
    private LocalDateTime dataImportacao;

    private Boolean ativo;
    private String cidade;
    private String uf;
    private String tipo;
    private String telefone;
    private String telefone2;
    private String celular;
    private String contatos;

    @Column(columnDefinition = "TEXT")
    private String observacoes;

    private String email;
    private String parceiro;

    @Column(name = "idparceiro")
    private Integer idParceiro;

    @Column(name = "verificar_backup")
    private Boolean verificarBackup;
}