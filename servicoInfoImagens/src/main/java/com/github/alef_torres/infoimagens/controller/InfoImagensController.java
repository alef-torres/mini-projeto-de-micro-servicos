package com.github.alef_torres.infoimagens.controller;

import com.github.alef_torres.infoimagens.service.infoImagensService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/info-imagens")
public class InfoImagensController {

    private final infoImagensService service;

    @Autowired
    public InfoImagensController(infoImagensService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public String getFrase(@PathVariable int id) {
        return service.getFraseByLinha(id);
    }
}
