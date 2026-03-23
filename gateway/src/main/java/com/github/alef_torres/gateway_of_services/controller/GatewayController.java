package com.github.alef_torres.gateway_of_services.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/gateway")
public class GatewayController {

    private final RestTemplate restTemplate;

    public GatewayController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDadosCompletos(@PathVariable int id) {
        String frase;
        byte[] imagemBytes;

        // Prepara cabeçalhos de autenticação para os microserviços
        HttpHeaders internalHeaders = new HttpHeaders();
        internalHeaders.set("Gateway-Auth", "secret-gateway-key");
        internalHeaders.set("Origin", "http://localhost:8080");
        HttpEntity<String> entity = new HttpEntity<>(internalHeaders);

        // 1. Chamar ServicoInfoImagens (Porta 8082)
        try {
            ResponseEntity<String> responseInfo = restTemplate.exchange(
                    "http://localhost:8082/info-imagens/" + id,
                    HttpMethod.GET,
                    entity,
                    String.class
            );
            frase = responseInfo.getBody();
        } catch (ResourceAccessException e) {
            return ResponseEntity.status(503).body("O serviço 'servicoInfoImagens' está offline.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro ao chamar 'servicoInfoImagens': " + e.getMessage());
        }

        // 2. Chamar ServicoImagens (Porta 8081)
        try {
            ResponseEntity<byte[]> responseImg = restTemplate.exchange(
                    "http://localhost:8081/imagens?id=" + id,
                    HttpMethod.GET,
                    entity,
                    byte[].class
            );
            imagemBytes = responseImg.getBody();
        } catch (ResourceAccessException e) {
            return ResponseEntity.status(503).body("O serviço 'servicoImagens' está offline.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro ao chamar 'servicoImagens': " + e.getMessage());
        }

        // 3. Montar Resposta Final (Como Imagem + Metadados nos Headers)
        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.setContentType(MediaType.IMAGE_JPEG);
        
        // Adicionando os metadados requisitados nos Headers
        responseHeaders.set("X-Response-Id", String.valueOf(id));
        responseHeaders.set("X-Response-Frase", frase);
        responseHeaders.set("X-Response-Data", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        return new ResponseEntity<>(imagemBytes, responseHeaders, HttpStatus.OK);
    }
}
