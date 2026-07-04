package com.example.api_docker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MensagemController {

    @GetMapping("/mensagem")
    public String mensagem() {
        return "API Spring Boot rodando em um container Docker!";
    }
}