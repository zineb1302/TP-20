package com.example.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application principale du microservice Client
 * Gere les informations des clients du systeme
 * @author Zineb - TP Microservices 2026
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ClientServiceApplication {

    public static void main(String[] args) {
        System.out.println("=== Demarrage du Service Client ===");
        SpringApplication.run(ClientServiceApplication.class, args);
        System.out.println("=== Service Client operationnel sur le port 8081 ===");
    }
}
