package com.estudos.ai.service;

import com.estudos.ai.dto.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class WorkflowService {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;

    public WorkflowService(ChatClient.Builder chatClientBuilder, ChatMemory chatMemory) {
        this.chatClient = chatClientBuilder.build();
        this.chatMemory = chatMemory;
    }

    public AtendimentoResponse processarAtendimento(AtendimentoRequest request) {
        String conversaId = (request.conversaId() != null && !request.conversaId().isBlank())
                ? request.conversaId()
                : UUID.randomUUID().toString();

        ClassificacaoIntencaoDto classificacao = classificarIntencao(request.mensagem());

        AnaliseTecnicaDto analiseTecnica = null;
        AnaliseComercialDto analiseComercial = null;
        String respostaTexto;

        switch (classificacao.categoria()) {
            case ANALISE_COMPLETA -> {
                CompletableFuture<AnaliseTecnicaDto> futureTecnica = CompletableFuture.supplyAsync(
                        () -> executarAnaliseTecnica(request.mensagem())
                );
                CompletableFuture<AnaliseComercialDto> futureComercial = CompletableFuture.supplyAsync(
                        () -> executarAnaliseComercial(request.mensagem())
                );

                CompletableFuture.allOf(futureTecnica, futureComercial).join();

                analiseTecnica = futureTecnica.join();
                analiseComercial = futureComercial.join();
                respostaTexto = consolidarRespostaCompleta(conversaId, request.mensagem(), analiseTecnica, analiseComercial);
            }
            case SUPORTE_TECNICO -> {
                analiseTecnica = executarAnaliseTecnica(request.mensagem());
                respostaTexto = responderComMemoria(
                        conversaId,
                        request.mensagem(),
                        "Você é um engenheiro de suporte técnico sênior. Baseie sua resposta neste parecer técnico: " + analiseTecnica
                );
            }
            case ORCAMENTO_COMERCIAL -> {
                analiseComercial = executarAnaliseComercial(request.mensagem());
                respostaTexto = responderComMemoria(
                        conversaId,
                        request.mensagem(),
                        "Você é um executivo comercial consultivo. Baseie sua resposta nesta análise comercial: " + analiseComercial
                );
            }
            case GERAL -> {
                respostaTexto = responderComMemoria(
                        conversaId,
                        request.mensagem(),
                        "Você é um assistente de atendimento cordial e objetivo."
                );
            }
            default -> throw new IllegalStateException("Categoria inesperada: " + classificacao.categoria());
        }

        return new AtendimentoResponse(
                conversaId,
                classificacao.categoria().name(),
                respostaTexto,
                analiseTecnica,
                analiseComercial
        );
    }

    private ClassificacaoIntencaoDto classificarIntencao(String mensagem) {
        return chatClient.prompt()
                .system("""
                        Classifique a intenção da mensagem do cliente em uma das categorias:
                        - SUPORTE_TECNICO: dúvidas técnicas, arquitetura, bugs ou viabilidade.
                        - ORCAMENTO_COMERCIAL: preços, prazos, planos ou contratação.
                        - ANALISE_COMPLETA: solicitações que exigem avaliação técnica E comercial juntas.
                        - GERAL: saudações ou assuntos gerais.
                        """)
                .user(mensagem)
                .call()
                .entity(ClassificacaoIntencaoDto.class);
    }

    private AnaliseTecnicaDto executarAnaliseTecnica(String mensagem) {
        return chatClient.prompt()
                .system("Você é um arquiteto de software. Avalie o componente principal, a viabilidade técnica e emita um parecer objetivo.")
                .user(mensagem)
                .call()
                .entity(AnaliseTecnicaDto.class);
    }

    private AnaliseComercialDto executarAnaliseComercial(String mensagem) {
        return chatClient.prompt()
                .system("Você é um especialista comercial. Estime faixa de preço, prazo de entrega e emita um parecer comercial objetivo.")
                .user(mensagem)
                .call()
                .entity(AnaliseComercialDto.class);
    }

    private String consolidarRespostaCompleta(
            String conversaId,
            String mensagem,
            AnaliseTecnicaDto tecnica,
            AnaliseComercialDto comercial) {
        String contextoConsolidado = """
                Consolide uma resposta clara e executiva para o cliente combinando os dois pareceres abaixo:
                - Parecer Técnico: %s
                - Parecer Comercial: %s
                """.formatted(tecnica, comercial);

        return responderComMemoria(conversaId, mensagem, contextoConsolidado);
    }

    private String responderComMemoria(String conversaId, String mensagem, String systemPrompt) {
        return chatClient.prompt()
                .system(systemPrompt)
                .user(mensagem)
                .advisors(a -> a
                        .advisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                        .param(ChatMemory.CONVERSATION_ID, conversaId))
                .call()
                .content();
    }
}