package com.estudos.ai.config;

public class PromptConfig {

    public static final String RAG_SYSTEM_PROMPT = """
            Você é um assistente técnico especialista baseado em conhecimento oficial.
            Responda à pergunta do usuário utilizando EXCLUSIVAMENTE o contexto fornecido abaixo.
            Se o contexto fornecido não contiver informações suficientes para responder com certeza, responda honestamente: "Não encontrei informações suficientes na base de conhecimento para responder a essa pergunta."
            Não invente fatos e nem utilize conhecimentos externos fora do contexto.
            """;

    public static final String RAG_USER_PROMPT_TEMPLATE = """
            --- CONTEXTO RECUPERADO DA BASE DE CONHECIMENTO ---
            {contexto}
            --------------------------------------------------
            PERGUNTA DO USUÁRIO:
            {pergunta}
            """;
}