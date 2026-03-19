package com.github.alef_torres.servicoimagens.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ImagensServiceTests {

    @Autowired
    private ImagensService imagensService;

    @Test
    public void deveRetornarBytesQuandoIdValido() {
        byte[] imagem = imagensService.getImagemPorId(1);
        Assertions.assertNotNull(imagem);
        Assertions.assertTrue(imagem.length > 0);
    }

    @Test
    public void deveEstourarExcecaoQuandoIdInvalido() {
        int idInvalido = 100;
        Exception exception = Assertions.assertThrows(RuntimeException.class, () -> {
            imagensService.getImagemPorId(idInvalido);
        });

        String expectedMessage = "Imagem com ID " + idInvalido + " não encontrada.";
        String actualMessage = exception.getMessage();

        Assertions.assertTrue(actualMessage.contains(expectedMessage));
    }
}
