package com.framework.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Ponto de entrada unificado para o ecossistema de microsserviços.
 * Realiza o roteamento inteligente baseado no Spring Cloud Gateway.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {
    public static void main(String[] args) {
        System.out.println("[API Gateway] Inicializando barramento de roteamento na porta 8080...");
        SpringApplication.run(GatewayApplication.class, args);
    }
}