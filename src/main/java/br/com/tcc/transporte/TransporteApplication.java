package br.com.tcc.transporte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class TransporteApplication {

	public static void main(String[] args) {
		SpringApplication.run(TransporteApplication.class, args);
	}

	// Bean responsável por permitir requisições HTTP para APIs externas
	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}
}