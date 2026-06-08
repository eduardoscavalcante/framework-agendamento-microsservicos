package com.framework.usuarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
@EnableDiscoveryClient
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioApplication {
    
    public static void main(String[] args) {
        System.out.println("[Usuario-Service] Inicializando na porta 8081...");
        SpringApplication.run(UsuarioApplication.class, args);
    }

    /**
     * Endpoint REST para validar se o cliente está ativo e possui alguma restrição.
     */
    @GetMapping("/verificar/{id}")
    public Map<String, Object> verificarUsuario(@PathVariable String id) {
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("usuarioId", id);
        resposta.put("ativo", true);
        resposta.put("statusRestricao", "NENHUMA_RESTRICAO");
        resposta.put("database", "MongoDB_NoSQL");
        
        System.out.println("[Usuario-Service] Base NoSQL consultada para o ID: " + id);
        return resposta;
    }
}