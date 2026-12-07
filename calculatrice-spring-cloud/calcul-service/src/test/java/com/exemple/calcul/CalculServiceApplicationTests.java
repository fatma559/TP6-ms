package com.exemple.calcul;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Le test ne contacte ni config-service ni Eureka : les proprietes necessaires sont fournies ici
@SpringBootTest(properties = {
		"spring.config.import=",
		"spring.cloud.config.enabled=false",
		"eureka.client.enabled=false",
		"spring.grpc.server.port=0",
		"calcul.max-operande=1000",
		"calcul.message=test",
		"calculatrice.equipe=test"
})
class CalculServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}
