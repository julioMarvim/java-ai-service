package com.estudos.ai.controller;

import com.estudos.ai.service.VectorStoreService;
import org.springframework.ai.document.Document;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/conhecimento")
public class ConhecimentoController {

    private final VectorStoreService vectorStoreService;

    public ConhecimentoController(VectorStoreService vectorStoreService) {
        this.vectorStoreService = vectorStoreService;
    }

    public record IngestaoRequest(
            String texto,
            String categoria,
            String fonte
    ) {
    }

    public record ChunkResposta(
            String id,
            String conteudo,
            Map<String, Object> metadados
    ) {
    }

    @PostMapping("/ingerir")
    public ResponseEntity<String> ingerir(@RequestBody IngestaoRequest request) {
        vectorStoreService.ingerirTexto(
                request.texto(),
                request.categoria(),
                request.fonte()
        );
        return ResponseEntity.ok("Conteúdo processado, vetorizado e armazenado com sucesso!");
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ChunkResposta>> buscar(
            @RequestParam("query") String query,
            @RequestParam(value = "topK", defaultValue = "3") int topK,
            @RequestParam(value = "categoria", required = false) String categoria) {

        List<Document> documentos = vectorStoreService.buscarSimilaridade(query, topK, categoria);

        List<ChunkResposta> resposta = documentos.stream()
                .map(doc -> new ChunkResposta(
                        doc.getId(),
                        doc.getText(),
                        doc.getMetadata()
                ))
                .toList();

        return ResponseEntity.ok(resposta);
    }
}