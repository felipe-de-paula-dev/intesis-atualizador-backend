package com.instesis.atualizador_intesis.domain;

import java.util.Date;
import java.util.List;

public record AtualizacaoDTO(
        String descricao,
        Date data,
        Boolean hom,
        Boolean prd,
        Integer id_aplicacao,
        List<Integer> idArquivos,
        List<Integer> idEmpresas
) {
}
