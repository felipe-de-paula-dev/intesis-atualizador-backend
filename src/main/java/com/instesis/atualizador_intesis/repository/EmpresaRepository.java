package com.instesis.atualizador_intesis.repository;

import com.instesis.atualizador_intesis.domain.Arquivo;
import com.instesis.atualizador_intesis.domain.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    List<Empresa> findAllByOrderByIdDesc();

    @Query("SELECT aa.empresa FROM AtualizacaoEmpresa aa WHERE aa.atualizacao.id = :idAtualizacao")
    List<Empresa> findAllByIdAtualizacao(@Param("idAtualizacao") Integer idAtualizacao);
}
