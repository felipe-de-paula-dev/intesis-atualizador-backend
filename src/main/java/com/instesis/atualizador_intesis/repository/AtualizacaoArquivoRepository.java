package com.instesis.atualizador_intesis.repository;

import com.instesis.atualizador_intesis.domain.AtualizacaoArquivo;
import com.instesis.atualizador_intesis.domain.AtualizacaoEmpresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtualizacaoArquivoRepository extends JpaRepository<AtualizacaoArquivo, Integer> {
}
