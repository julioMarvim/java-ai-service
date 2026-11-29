package com.estudos.ai.dto;

import java.util.List;

public record RagResposta(
        String pergunta,
        String resposta,
        List<ChunkResposta> fontes
) {
}