package com.instesis.atualizador_intesis.repository;

import com.instesis.atualizador_intesis.domain.Aplicacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AplicacaoRepository extends JpaRepository<Aplicacao, Integer> {
}
