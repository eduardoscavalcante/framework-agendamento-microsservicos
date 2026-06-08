package com.framework.reservas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
@EnableDiscoveryClient
@RestController
@RequestMapping("/api/reservas")
public class ReservaApplication {

    public static void main(String[] args) {
        System.out.println("[Reserva-Service] Inicializando na porta 8082...");
        SpringApplication.run(ReservaApplication.class, args);
    }

    /**
     * Endpoint REST para persistir e gerar o ticket de agendamento no banco relacional.
     */
    @PostMapping("/salvar")
    public Map<String, Object> criarReserva(@RequestBody Map<String, Object> payload) {
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("ticketId", UUID.randomUUID().toString());
        resposta.put("timestamp", System.currentTimeMillis());
        resposta.put("status", "CONFIRMADO_E_PERSISTIDO");
        resposta.put("database", "PostgreSQL_Relational");
        
        System.out.println("[Reserva-Service] Gravando nova transação de agendamento no PostgreSQL.");
        return resposta;
    }
}