package com.estudos.ai.dto;

import java.util.List;

public record AnaliseProdutoDto(
        String codigoProduto,
        String nomeProduto,
        double precoAtual,
        int quantidadeEstoque,
        String statusRecomendacao,
        List<String> justificativas
) {
}