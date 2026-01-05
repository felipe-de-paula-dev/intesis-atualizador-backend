package com.instesis.atualizador_intesis.repository;


import com.instesis.atualizador_intesis.domain.Arquivo;
import com.instesis.atualizador_intesis.domain.Atualizacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;


@Repository
public interface ArquivoRepository extends JpaRepository<Arquivo, Integer>, JpaSpecificationExecutor<Arquivo> {
    @Query("SELECT aa.arquivo FROM AtualizacaoArquivo aa WHERE aa.atualizacao.id = :idAtualizacao")
    List<Arquivo> findAllByIdAtualizacao(@Param("idAtualizacao") Integer idAtualizacao);
}
