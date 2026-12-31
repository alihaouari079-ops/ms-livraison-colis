package com.livraison.colis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients // active les appels vers les autres microservices
public class ColisServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ColisServiceApplication.class, args);
	}

}