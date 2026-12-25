package it.esempio.hello;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
	title = "API di saluto",
	version = "1.0",
	description = "API per ottenere saluti personalizzati."
))
public class SbxHelloApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbxHelloApplication.class, args);
	}

}
