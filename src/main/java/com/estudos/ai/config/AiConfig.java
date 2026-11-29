package com.estudos.ai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder
                .defaultSystem(
                        "Você é um assistente técnico especialista em análise visual e processamento multimodal. "
                                + "Analise as imagens e solicitações enviadas com detalhamento e precisão técnica.")
                .build();
    }
}