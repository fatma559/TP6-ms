package com.exemple.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Les routes sont creees automatiquement a partir de l'annuaire Eureka
// (spring.cloud.gateway.server.webflux.discovery.locator, voir application.yml).
@SpringBootApplication
public class GatewayServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
}
