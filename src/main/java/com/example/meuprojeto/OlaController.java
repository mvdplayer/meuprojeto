package com.example.meuprojeto;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OlaController {
    @GetMapping("/")
    public String home() {
        return "Servidor Spring rodando liso no Bazzite! Teclado brilhando e código funcionando.";
    }
}
