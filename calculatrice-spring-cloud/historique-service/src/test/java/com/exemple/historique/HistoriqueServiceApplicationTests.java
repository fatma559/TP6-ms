package com.exemple.historique;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Le test ne contacte ni config-service ni Eureka : les proprietes necessaires sont fournies ici
@SpringBootTest(properties = {
		"spring.config.import=",
		"spring.cloud.config.enabled=false",
		"eureka.client.enabled=false",
		"historique.max-operations=50",
		"historique.message=test",
		"calculatrice.equipe=test"
})
class HistoriqueServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}
