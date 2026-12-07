package com.exemple.historique;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;

import com.exemple.historique.config.HistoriqueParams;

@SpringBootApplication
@EnableFeignClients
@EnableConfigurationProperties(HistoriqueParams.class) // TP5, etape D.5
public class HistoriqueServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HistoriqueServiceApplication.class, args);
	}
}
