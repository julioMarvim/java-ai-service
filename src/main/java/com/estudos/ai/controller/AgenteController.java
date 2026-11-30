package com.estudos.ai.controller;

import com.estudos.ai.dto.AnaliseProdutoDto;
import com.estudos.ai.service.AgenteEstoqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/agente")
public class AgenteController {

    private final AgenteEstoqueService agenteEstoqueService;

    public AgenteController(AgenteEstoqueService agenteEstoqueService) {
        this.agenteEstoqueService = agenteEstoqueService;
    }

    public record AnaliseRequest(String codigoProduto, String objetivo) {
    }

    @PostMapping("/analisar-estoque")
    public ResponseEntity<AnaliseProdutoDto> analisarEstoque(@RequestBody AnaliseRequest request) {
        AnaliseProdutoDto analise = agenteEstoqueService.analisarProduto(
                request.codigoProduto(),
                request.objetivo()
        );
        return ResponseEntity.ok(analise);
    }
}