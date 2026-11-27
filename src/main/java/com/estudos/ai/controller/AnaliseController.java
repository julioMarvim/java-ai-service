package com.estudos.ai.controller;

import com.estudos.ai.service.MultimodalAnaliseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

@RestController
@RequestMapping("/api/v1/analise")
public class AnaliseController {
    private final MultimodalAnaliseService analiseService;

    public AnaliseController(MultimodalAnaliseService analiseService) {
        this.analiseService = analiseService;
    }

    @PostMapping(value = "/multimodal", consumes = MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> analisarMultimodal(
            @RequestParam("instrucao") String instrucao,
            @RequestParam("imagem") MultipartFile imagem)
            throws IOException {

        String resultado = analiseService.analisarImagemETexto(instrucao, imagem);
        return ResponseEntity.ok(resultado);
    }
}

