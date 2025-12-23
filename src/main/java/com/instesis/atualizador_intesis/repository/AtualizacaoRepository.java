package com.instesis.atualizador_intesis.repository;


import com.instesis.atualizador_intesis.domain.Atualizacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;


@Repository
public interface AtualizacaoRepository extends JpaRepository<Atualizacao, Integer>, JpaSpecificationExecutor<Atualizacao> {
    @Query("SELECT a FROM Atualizacao a WHERE " +
            "(:codigo IS NULL OR a.id = :codigo) AND " +
            "(:aplicacao IS NULL OR a.aplicacao.id = :aplicacao) AND " +
            "(cast(:inicio as timestamp) IS NULL OR a.data >= :inicio) AND " +
            "(cast(:fim as timestamp) IS NULL OR a.data <= :fim)")
    Page<Atualizacao> findByIdAndDataBetween(
            @Param("codigo") Integer codigo,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim,
            @Param("aplicacao") Integer aplicacao,
            Pageable pageable);
}
