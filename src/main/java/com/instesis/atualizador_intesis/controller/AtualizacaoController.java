package com.instesis.atualizador_intesis.controller;

import com.instesis.atualizador_intesis.Service.AtualizacaoService;
import com.instesis.atualizador_intesis.domain.Atualizacao;
import com.instesis.atualizador_intesis.domain.AtualizacaoDTO;
import com.instesis.atualizador_intesis.repository.AtualizacaoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/atualizacao")
public class AtualizacaoController {

    @Autowired
    private AtualizacaoRepository repo;

    @Autowired
    private AtualizacaoService service;

    @GetMapping("/pesquisar")
    public Page<Atualizacao> pesquisar(
            @RequestParam(required = false) String codigo,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestParam(required = false) String aplicacao,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Integer codigoInt = service.parseInteger(codigo);
        Integer aplicacaoInt = service.parseInteger(aplicacao);

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return repo.findByIdAndDataBetween(codigoInt, inicio, fim, aplicacaoInt, pageable);
    }

    @PostMapping("/salvar")
    public ResponseEntity<String> salvarAtualizacao(@RequestBody AtualizacaoDTO dto){
        return service.salvar(dto);
    }

    @GetMapping
    public Optional<Atualizacao> getById(@RequestParam("id") Integer id){
        return repo.findById(id);
    }

    @DeleteMapping
    @Transactional
    public ResponseEntity<String> deletarAtualizacao(@RequestParam("id") Integer id){
        try{
            repo.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body("Atualização Excluida com sucesso.");
        } catch (Exception e) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Falha ao excluir atualização.");
            throw new RuntimeException(e);
        }
    }
}
