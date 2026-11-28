package com.estudos.ai.dto;

import java.util.Map;

public record ChunkResposta(
        String id,
        String conteudo,
        Map<String, Object> metadados
) {
}