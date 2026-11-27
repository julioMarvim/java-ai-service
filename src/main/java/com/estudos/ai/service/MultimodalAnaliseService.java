package com.estudos.ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.io.InputStreamResource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class MultimodalAnaliseService {
    private final ChatClient chatClient;

    public MultimodalAnaliseService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String analisarImagemETexto(String instrucao, MultipartFile imagem) throws IOException {
        var resource = new InputStreamResource(imagem.getInputStream());
        var mimeType = imagem.getContentType() != null ? imagem.getContentType() : "image/jpeg";
        return chatClient.prompt()
                .user(userSpec -> userSpec.text(instrucao).media(MimeTypeUtils.parseMimeType(mimeType), resource))
                .call().content();
    }
}