package com.github.alef_torres.infoimagens.service;

import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class infoImagensService {

    private final Path filePath = Paths.get("src/main/java/com/github/alef_torres/infoimagens/repository/infoImagens.txt");

    public String getFraseByLinha(int numeroLinha) {
        try {
            List<String> linhas = Files.readAllLines(filePath);
            int totalLinhas = linhas.size();

            if (numeroLinha > 0 && numeroLinha <= totalLinhas) {
                return linhas.get(numeroLinha - 1);
            } else {
                return "Linha não encontrada. O arquivo possui " + totalLinhas + " linhas.";
            }
        } catch (IOException e) {
            return "Erro ao ler o arquivo: " + e.getMessage();
        }
    }
}
