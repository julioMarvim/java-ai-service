package com.estudos.ai.controller;

import com.estudos.ai.dto.ChunkResposta;
import com.estudos.ai.dto.IngestaoRequest;
import com.estudos.ai.service.VectorStoreService;
import org.springframework.ai.document.Document;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/v1/conhecimento")
public class ConhecimentoController {

    private final VectorStoreService vectorStoreService;

    public ConhecimentoController(VectorStoreService vectorStoreService) {
        this.vectorStoreService = vectorStoreService;
    }

    @PostMapping("/ingerir")
    public ResponseEntity<Void> ingerir(@RequestBody IngestaoRequest request) {
        vectorStoreService.ingerirTexto(
                request.texto(),
                request.categoria(),
                request.fonte()
        );
        return ResponseEntity.status(HttpStatus.CREATED).build();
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