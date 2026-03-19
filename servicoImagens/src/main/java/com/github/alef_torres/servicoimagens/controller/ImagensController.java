package com.github.alef_torres.servicoimagens.controller;

import com.github.alef_torres.servicoimagens.services.ImagensService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/imagens")
public class ImagensController {

    private final ImagensService imagensService;

    public ImagensController(ImagensService imagensService) {
        this.imagensService = imagensService;
    }

    @GetMapping
    public ResponseEntity<byte[]> getImagens(@RequestParam int id) {
        byte[] imagem = imagensService.getImagemPorId(id);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imagem);
    }
}
