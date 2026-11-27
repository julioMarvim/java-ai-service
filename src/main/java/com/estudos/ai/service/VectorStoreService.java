package com.estudos.ai.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class VectorStoreService {

    private final VectorStore vectorStore;

    public VectorStoreService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void ingerirTexto(String texto, String categoria, String fonte) {
        Map<String, Object> metadados = Map.of(
                "categoria", categoria,
                "fonte", fonte
        );
        Document documento = new Document(texto, metadados);
        TokenTextSplitter splitter = new TokenTextSplitter();
        List<Document> chunks = splitter.apply(List.of(documento));
        vectorStore.add(chunks);
    }

    public List<Document> buscarSimilaridade(String query, int topK, String categoria) {
        SearchRequest.Builder requestBuilder = SearchRequest.builder()
                .query(query)
                .topK(topK);

        if (categoria != null && !categoria.isBlank()) {
            FilterExpressionBuilder b = new FilterExpressionBuilder();
            requestBuilder.filterExpression(b.eq("categoria", categoria).build());
        }

        return vectorStore.similaritySearch(requestBuilder.build());
    }
}