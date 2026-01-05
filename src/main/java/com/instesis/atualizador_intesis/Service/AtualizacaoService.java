package com.instesis.atualizador_intesis.Service;

import com.instesis.atualizador_intesis.domain.*;
import com.instesis.atualizador_intesis.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AtualizacaoService {

    @Autowired
    public AtualizacaoRepository atualizacaoRepository;

    @Autowired
    public AplicacaoRepository aplicacaoRepository;

    @Autowired
    public ArquivoRepository arquivoRepository;

    @Autowired
    public EmpresaRepository empresaRepository;

    @Autowired
    public AtualizacaoEmpresaRepository atualizacaoEmpresaRepository;

    @Autowired
    public AtualizacaoArquivoRepository atualizacaoArquivoRepository;

    public static Integer parseInteger(String text){
        try{
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    @Transactional
    public ResponseEntity<String> salvar(AtualizacaoDTO dto){

        Atualizacao lastAtualizacao;

        if(dto.descricao().isEmpty() || dto.idArquivos().isEmpty() || dto.idEmpresas().isEmpty()){
            return ResponseEntity.status(500).body("Verifique nome, arquivos ou clientes selecionados.");
        }

        try{
            Atualizacao atualizacao = new Atualizacao();
            atualizacao.setAplicacao(aplicacaoRepository.getReferenceById(dto.id_aplicacao()));
            atualizacao.setData(dto.data());
            atualizacao.setPrd(dto.prd());
            atualizacao.setHom(dto.hom());
            atualizacao.setDescricao(dto.descricao());

            lastAtualizacao = atualizacaoRepository.save(atualizacao);

            List<AtualizacaoArquivo> arquivos = dto.idArquivos().stream().map(arq -> {
                AtualizacaoArquivo a = new AtualizacaoArquivo();
                a.setAtualizacao(lastAtualizacao);
                a.setArquivo(arquivoRepository.getReferenceById(arq));
                a.setTamanho(10);
                return a;
            }).toList();

            List<AtualizacaoEmpresa> empresas = dto.idEmpresas().stream().map(emp -> {
                AtualizacaoEmpresa e = new AtualizacaoEmpresa();
                e.setAtualizacao(lastAtualizacao);
                e.setEmpresa(empresaRepository.getReferenceById(emp));
                return e;
            }).toList();

            atualizacaoEmpresaRepository.saveAll(empresas);
            atualizacaoArquivoRepository.saveAll(arquivos);
            return ResponseEntity.status(HttpStatus.OK).body("Atualização Salva com sucesso.");
        } catch (RuntimeException e) {
            throw new RuntimeException("Erro ao processar transação: " + e.getMessage());
        }
    }

}