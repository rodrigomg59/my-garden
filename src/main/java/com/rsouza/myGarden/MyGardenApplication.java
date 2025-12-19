package com.rsouza.myGarden;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyGardenApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyGardenApplication.class, args);
		System.out.println("\n\n\uD83D\uDE80 Swagger UI disponível em: http://localhost:8080/swagger-ui.html\n");

	}

}
