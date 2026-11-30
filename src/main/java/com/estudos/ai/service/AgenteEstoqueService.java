package com.estudos.ai.service;

import com.estudos.ai.dto.AnaliseProdutoDto;
import com.estudos.ai.tools.EstoqueTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AgenteEstoqueService {

    private final ChatClient chatClient;
    private final EstoqueTools estoqueTools;

    public AgenteEstoqueService(ChatClient chatClient, EstoqueTools estoqueTools) {
        this.chatClient = chatClient;
        this.estoqueTools = estoqueTools;
    }

    public AnaliseProdutoDto analisarProduto(String codigoProduto, String objetivoAnalise) {
        String promptUsuario = """
                Analise a situação de estoque e preço do produto com código %s.
                Objetivo da análise: %s.
                Consulte o sistema de estoque usando a ferramenta disponível antes de formular a resposta final.
                """.formatted(codigoProduto, objetivoAnalise);

        return chatClient.prompt()
                .system("Você é um agente especialista em gestão de inventário e decisão de compras e vendas para e-commerce.")
                .user(promptUsuario)
                .tools(estoqueTools)
                .call()
                .entity(AnaliseProdutoDto.class);
    }
}