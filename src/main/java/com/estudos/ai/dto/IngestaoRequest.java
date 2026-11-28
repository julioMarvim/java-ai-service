package com.estudos.ai.dto;

public record IngestaoRequest(
        String texto,
        String categoria,
        String fonte
) {
}