package com.github.alef_torres.gateway_of_services.dto;

import java.time.LocalDateTime;

public class ResponseDTO {
    private int id;
    private String frase;
    private LocalDateTime dataDeSolicitacao;
    private String imagem; // Base64

    public ResponseDTO() {}

    public ResponseDTO(int id, String frase, LocalDateTime dataDeSolicitacao, String imagem) {
        this.id = id;
        this.frase = frase;
        this.dataDeSolicitacao = dataDeSolicitacao;
        this.imagem = imagem;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFrase() { return frase; }
    public void setFrase(String frase) { this.frase = frase; }

    public LocalDateTime getDataDeSolicitacao() { return dataDeSolicitacao; }
    public void setDataDeSolicitacao(LocalDateTime dataDeSolicitacao) { this.dataDeSolicitacao = dataDeSolicitacao; }

    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }
}
