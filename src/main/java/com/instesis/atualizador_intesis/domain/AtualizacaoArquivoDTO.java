package com.instesis.atualizador_intesis.domain;

public record AtualizacaoArquivoDTO(
        Long id_atualizacao,
        Long id_arquivo,
        Long tamanho
) {
}
