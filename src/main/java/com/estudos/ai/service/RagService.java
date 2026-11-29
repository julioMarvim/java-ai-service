package com.estudos.ai.service;

import com.estudos.ai.config.PromptProperties;
import com.estudos.ai.dto.ChunkResposta;
import com.estudos.ai.dto.RagRequest;
import com.estudos.ai.dto.RagResposta;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RagService {

    private final VectorStoreService vectorStoreService;
    private final ChatClient chatClient;
    private final PromptProperties promptProperties;

    public RagService(VectorStoreService vectorStoreService, ChatClient chatClient, PromptProperties promptProperties) {
        this.vectorStoreService = vectorStoreService;
        this.chatClient = chatClient;
        this.promptProperties = promptProperties;
    }

    public RagResposta responderComContexto(RagRequest request) {
        List<Document> documentos = vectorStoreService.buscarSimilaridade(
                request.pergunta(),
                request.topK(),
                request.categoria()
        );

        String contexto = documentos.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n\n"));

        String resposta = chatClient.prompt()
                .system(promptProperties.ragSystem())
                .user(u -> u
                        .text(promptProperties.ragUserTemplate())
                        .param("contexto", contexto)
                        .param("pergunta", request.pergunta()))
                .call()
                .content();

        List<ChunkResposta> fontes = documentos.stream()
                .map(doc -> new ChunkResposta(
                        doc.getId(),
                        doc.getText(),
                        doc.getMetadata()
                ))
                .toList();

        return new RagResposta(request.pergunta(), resposta, fontes);
    }
}