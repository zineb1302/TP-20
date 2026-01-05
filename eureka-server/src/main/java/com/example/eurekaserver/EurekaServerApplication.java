package com.example.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Point d'entree du serveur de decouverte Eureka
 * @author Zineb
 */
@EnableEurekaServer
@SpringBootApplication
public class EurekaServerApplication {

    public static void main(String[] args) {
        System.out.println("Demarrage du serveur Eureka...");
        SpringApplication.run(EurekaServerApplication.class, args);
        System.out.println("Serveur Eureka demarre sur le port 8761");
    }
}
