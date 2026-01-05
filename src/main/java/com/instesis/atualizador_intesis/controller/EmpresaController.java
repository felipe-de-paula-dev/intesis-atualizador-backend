package com.instesis.atualizador_intesis.controller;

import com.instesis.atualizador_intesis.domain.Arquivo;
import com.instesis.atualizador_intesis.domain.Empresa;
import com.instesis.atualizador_intesis.repository.EmpresaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {

    @Autowired
    private EmpresaRepository repository;

    @GetMapping
    public List<Empresa> listarTodos() {
        return repository.findAllByOrderByIdDesc();
    }
    @GetMapping("/listar/{idAtualizacao}")
    public List<Empresa> findall(@PathVariable Integer idAtualizacao){
        return repository.findAllByIdAtualizacao(idAtualizacao);
    }
}