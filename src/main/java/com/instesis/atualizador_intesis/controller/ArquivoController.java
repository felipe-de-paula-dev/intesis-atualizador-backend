package com.instesis.atualizador_intesis.controller;

import com.instesis.atualizador_intesis.domain.Arquivo;
import com.instesis.atualizador_intesis.repository.ArquivoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/arquivo")
public class ArquivoController {

    @Autowired
    private ArquivoRepository arquivo;

    @GetMapping("/listar")
    public List<Arquivo> findall(){
        return arquivo.findAll();
    }

    @GetMapping("/listar/{idAtualizacao}")
    public List<Arquivo> findall(@PathVariable Integer idAtualizacao){
        return arquivo.findAllByIdAtualizacao(idAtualizacao);
    }


}
