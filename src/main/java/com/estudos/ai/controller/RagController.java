package com.estudos.ai.controller;

import com.estudos.ai.dto.RagRequest;
import com.estudos.ai.dto.RagResposta;
import com.estudos.ai.service.RagService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/rag")
public class RagController {

    private final RagService ragService;

    public RagController(RagService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/perguntar")
    public ResponseEntity<RagResposta> perguntar(@RequestBody RagRequest request) {
        RagResposta resposta = ragService.responderComContexto(request);
        return ResponseEntity.ok(resposta);
    }
}