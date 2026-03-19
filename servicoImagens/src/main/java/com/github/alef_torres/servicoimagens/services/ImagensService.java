package com.github.alef_torres.servicoimagens.services;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

@Service
public class ImagensService {

    private final String IMAGENS_DIR = "src/main/java/com/github/alef_torres/servicoimagens/imagensRepository";

    public byte[] getImagemPorId(int id) {
        long totalImagens = getQuantidadeImagens();

        if (id > totalImagens || id <= 0) {
            throw new RuntimeException("Imagem com ID " + id + " não encontrada. Total de imagens: " + totalImagens);
        }

        Path path = Paths.get(IMAGENS_DIR, id + ".jpg");

        try {
            return Files.readAllBytes(path);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler o arquivo da imagem.", e);
        }
    }

    private long getQuantidadeImagens() {
        try (Stream<Path> files = Files.list(Paths.get(IMAGENS_DIR))) {
            return files.filter(file -> !Files.isDirectory(file)).count();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao listar o diretório de imagens.", e);
        }
    }
}
