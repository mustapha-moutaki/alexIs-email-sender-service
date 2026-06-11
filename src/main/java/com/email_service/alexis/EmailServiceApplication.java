package com.email_service.alexis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync // to enable asynchronous processing in the application
@SpringBootApplication
@EnableKafka
public class EmailServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(EmailServiceApplication.class, args);
	}

}
