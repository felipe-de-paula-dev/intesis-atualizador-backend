package com.instesis.atualizador_intesis.Service;

import com.instesis.atualizador_intesis.domain.Atualizacao;
import com.instesis.atualizador_intesis.repository.AtualizacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AtualizacaoService {

    @Autowired
    private AtualizacaoRepository repo;

    public static Integer parseInteger(String text){
        try{
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

}