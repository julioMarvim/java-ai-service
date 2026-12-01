package com.estudos.ai.dto;

public record ClassificacaoIntencaoDto(
        CategoriaIntencao categoria,
        double confianca,
        String justificativa
) {
    public enum CategoriaIntencao {
        SUPORTE_TECNICO,
        ORCAMENTO_COMERCIAL,
        ANALISE_COMPLETA,
        GERAL
    }
}