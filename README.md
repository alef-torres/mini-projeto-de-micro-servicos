# Desafio de Microserviços Spring Boot 🚀

Este projeto é uma demonstração de uma arquitetura de microserviços simplificada, utilizando **Spring Boot 3.4.4** e **Java 21**. O ecossistema é composto por um Gateway que orquestra a comunicação entre dois serviços especializados para entregar uma resposta consolidada ao cliente.

## 🏗️ Arquitetura do Sistema

O projeto está dividido em três componentes principais:

1.  **Gateway (`gateway`) - Porta 8080**:
    *   Ponto de entrada único para o cliente.
    *   Orquestra as chamadas para os microserviços internos.
    *   Consolida os dados: retorna a imagem no corpo da resposta e metadados (descrição e data) nos headers HTTP.
    *   Implementa segurança básica enviando um token de autenticação e cabeçalhos de origem.

2.  **Serviço de Imagens (`servicoImagens`) - Porta 8081**:
    *   Responsável por gerenciar e servir arquivos de imagem (`.jpg`) de um repositório local.
    *   Possui filtro de segurança que permite acesso apenas a requisições vindas do Gateway.

3.  **Serviço de Informações (`servicoInfoImagens`) - Porta 8082**:
    *   Responsável por fornecer descrições textuais baseadas em um arquivo de dados (`infoImagens.txt`).
    *   Também protegido por filtro de segurança para acesso exclusivo via Gateway.

---

## 🛠️ Tecnologias Utilizadas

*   **Linguagem:** Java 21
*   **Framework:** Spring Boot 3.4.4
*   **Gerenciador de Dependências:** Maven
*   **Comunicação:** REST (RestTemplate com Interceptores)
*   **Segurança:** Filtros de Servlet customizados para restrição de porta/origem.

---

## 🚀 Como Executar o Projeto

Siga os passos abaixo para rodar o projeto em sua máquina local:

### 1. Pré-requisitos
*   **Java 21** ou superior instalado.
*   **Maven** instalado (ou use o `mvnw` incluso nas pastas).

### 2. Clonar o Repositório
```bash
git clone https://github.com/alef-torres/mini-projeto-de-micro-servicos
cd mini-projeto-de-micro-servicos
```

### 3. Executar os Microserviços
Você deve iniciar os três serviços. Abra três terminais diferentes e execute os comandos abaixo em cada pasta correspondente:

*   **Terminal 1 (Serviço de Informações):**
    ```bash
    cd servicoInfoImagens
    ./mvnw spring-boot:run
    ```

*   **Terminal 2 (Serviço de Imagens):**
    ```bash
    cd servicoImagens
    ./mvnw spring-boot:run
    ```

*   **Terminal 3 (Gateway):**
    ```bash
    cd gateway
    ./mvnw spring-boot:run
    ```

### 4. Testar a Aplicação
Com os três serviços rodando, você pode acessar o Gateway através do navegador ou ferramenta como Postman/Insomnia:

**URL de Exemplo:**
`http://localhost:8080/gateway/1`

*   O número `1` no final da URL representa o ID da imagem/informação desejada (IDs válidos: 1 a 7).
*   **Resultado esperado:** Você verá a imagem no navegador. Se inspecionar os headers da resposta, encontrará:
    *   `X-Response-Id`: O ID solicitado.
    *   `X-Response-Frase`: A descrição da imagem vinda do serviço de informações.
    *   `X-Response-Data`: O timestamp da requisição.

---

## 🔒 Segurança e Restrições

Para garantir a integridade da arquitetura, os microserviços `servicoImagens` e `servicoInfoImagens` possuem um `PortFilter`. Isso significa que se você tentar acessá-los diretamente (ex: `http://localhost:8081/imagens?id=1`), receberá um erro **403 Forbidden**. O acesso é permitido estritamente através do Gateway (porta 8080).

---
Desenvolvido por [Alef Torres](https://github.com/alef_torres)
