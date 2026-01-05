package com.instesis.atualizador_intesis.controller;

import com.instesis.atualizador_intesis.domain.Arquivo;
import com.instesis.atualizador_intesis.repository.AtualizacaoArquivoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/atualizacao/arquivo")
public class AtualizacaoArquivoController {

    @Autowired
    public AtualizacaoArquivoRepository atualizacaoArquivoRepository;



}
