package com.estudos.ai.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class EstoqueTools {

    public record ConsultaEstoqueResult(String codigo, String nome, int saldoEstoque, double precoUnitario) {
    }

    @Tool(description = "Consulta o saldo atual de estoque e o preço unitário de um produto no sistema ERP corporativo através do seu código")
    public ConsultaEstoqueResult consultarEstoque(
            @ToolParam(description = "Código do produto no formato PROD-XXX, ex: PROD-101, PROD-102") String codigoProduto) {

        Map<String, ConsultaEstoqueResult> erpSimulado = Map.of(
                "PROD-101", new ConsultaEstoqueResult("PROD-101", "Notebook Gamer Pro", 2, 7500.00),
                "PROD-102", new ConsultaEstoqueResult("PROD-102", "Mouse Sem Fio Ergonômico", 150, 120.00),
                "PROD-103", new ConsultaEstoqueResult("PROD-103", "Monitor Ultrawide 34", 12, 2400.00)
        );

        return erpSimulado.getOrDefault(
                codigoProduto.toUpperCase(),
                new ConsultaEstoqueResult(codigoProduto, "Produto não encontrado", 0, 0.0)
        );
    }
}