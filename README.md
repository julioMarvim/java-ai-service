# Java AI Service (`java-ai-service`)

Projeto de módulo único em **Java 21** e **Spring Boot 3.3.5** focado em engenharia de Inteligência Artificial, cobrindo análise multimodal (texto + visão) e fundação para RAG (*Retrieval-Augmented Generation*) com busca vetorial.

---

## 🛠️ Tech Stack & Ferramentas

* **Linguagem & Runtime:** Java 21 (WSL 2 Ubuntu / Linux)
* **Framework Backend:** Spring Boot 3.3.5 (Spring MVC)
* **Framework de IA:** Spring AI 1.0.0
* **LLM (Chat & Visão):** Google Gemini (`gemini-2.5-flash`) via endpoint de compatibilidade OpenAI
* **Embeddings Locais:** ONNX Runtime embutido na JVM (`all-MiniLM-L6-v2`) via `spring-ai-transformers-embedding`
* **Banco Vetorial:** Qdrant em container Docker (`qdrant/qdrant:latest`) via gRPC (porta 6334)

---

## 📁 Estrutura do Projeto

```text
java-ai-service/
├── docker-compose.yml
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── estudos/
        │           └── ai/
        │               ├── JavaAiApplication.java
        │               ├── config/
        │               │   └── AiConfig.java
        │               ├── controller/
        │               │   ├── AnaliseController.java
        │               │   └── ConhecimentoController.java
        │               ├── dto/
        │               │   ├── ChunkResposta.java
        │               │   └── IngestaoRequest.java
        │               └── service/
        │                   ├── MultimodalAnaliseService.java
        │                   └── VectorStoreService.java
        └── resources/
            └── application.yml
```

---

## 🚀 Endpoints da API

### 1. Análise Multimodal (Visão + Texto)
* **`POST /api/v1/analise/multimodal`**
  * **Content-Type:** `multipart/form-data`
  * **Parâmetros:**
    * `instrucao` (Text): Instrução de análise para o modelo.
    * `imagem` (File): Arquivo de imagem (JPG/PNG).
  * **Resposta:** `200 OK` (Análise detalhada em Markdown gerada pela IA).

### 2. Ingestão de Conhecimento (ETL & Chunking)
* **`POST /api/v1/conhecimento/ingerir`**
  * **Content-Type:** `application/json`
  * **Body:**
    ```json
    {
      "texto": "Conteúdo a ser processado e fatiado em chunks...",
      "categoria": "arquitetura",
      "fonte": "documentacao_oficial"
    }
    ```
  * **Resposta:** `201 Created` (Textos divididos em chunks via `TokenTextSplitter`, convertidos em vetores locais e persistidos no Qdrant).

### 3. Busca Vetorial por Similaridade
* **`GET /api/v1/conhecimento/buscar`**
  * **Parâmetros Query:**
    * `query` (obrigatório): Pergunta ou termo de busca semântica.
    * `topK` (opcional, default `3`): Quantidade de chunks mais relevantes.
    * `categoria` (opcional): Filtro por metadado de categoria.
  * **Resposta:** `200 OK` (Lista de `ChunkResposta` com ID, texto e metadados).

---

## ⚙️ Como Executar o Projeto

### 1. Iniciar o Banco Vetorial (Qdrant)
No terminal do WSL 2 / Ubuntu:

```bash
docker compose up -d
```

### 2. Configurar a Chave de API
Exporte a sua chave do Gemini no terminal:

```bash
export GEMINI_API_KEY="sua_chave_gemini_aqui"
```

### 3. Compilar e Subir a Aplicação Spring Boot

```bash
mvn clean compile
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.