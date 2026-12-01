package com.estudos.ai.dto;

public record AnaliseTecnicaDto(
        String componente,
        boolean viabilidadeTecnica,
        String parecerTecnico
) {
}