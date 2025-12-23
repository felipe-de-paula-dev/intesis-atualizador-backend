package com.instesis.atualizador_intesis.repository;

import com.instesis.atualizador_intesis.domain.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    List<Empresa> findAllByOrderByIdDesc();
}
