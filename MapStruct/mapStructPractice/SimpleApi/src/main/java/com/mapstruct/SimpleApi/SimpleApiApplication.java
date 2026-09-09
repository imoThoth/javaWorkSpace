package com.mapstruct.SimpleApi;

import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
public class SimpleApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimpleApiApplication.class, args);


	}

	@Bean
	CommandLineRunner commandLineRunner(KafkaTemplate<String, String> kafkaTemplate){
		return args -> {
			for(int i = 0; i < 30; i++){
				kafkaTemplate.send("rawStockResponse", "Hello Kafka :)😒😒😒😒");
			}
		};
	}
}
