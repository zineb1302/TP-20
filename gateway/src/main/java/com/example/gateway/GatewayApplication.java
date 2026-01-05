package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.context.annotation.Bean;

/**
 * Passerelle API centrale pour l'architecture microservices
 * Routes les requetes vers les services enregistres dans Eureka
 * @author Zineb - TP Microservices 2026
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {

    public static void main(String[] args) {
        System.out.println("=== Initialisation de la Gateway API ===");
        SpringApplication.run(GatewayApplication.class, args);
        System.out.println("=== Gateway active sur le port 8888 ===");
    }

    @Bean
    public DiscoveryClientRouteDefinitionLocator localisateurRoutesDynamiques(
            ReactiveDiscoveryClient clientDecouverte,
            DiscoveryLocatorProperties proprietes) {
        return new DiscoveryClientRouteDefinitionLocator(clientDecouverte, proprietes);
    }
}
