package com.estudos.ai.dto;

public record AtendimentoResponse(
        String conversaId,
        String categoriaIdentificada,
        String respostaFinal,
        AnaliseTecnicaDto analiseTecnica,
        AnaliseComercialDto analiseComercial
) {
}