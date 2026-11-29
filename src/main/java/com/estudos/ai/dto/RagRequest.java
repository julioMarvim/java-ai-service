package com.estudos.ai.dto;

public record RagRequest(
        String pergunta,
        String categoria,
        int topK
) {
    public RagRequest {
        if (topK <= 0) {
            topK = 3;
        }
    }
}