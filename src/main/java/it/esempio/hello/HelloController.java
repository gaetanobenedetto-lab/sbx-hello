package it.esempio.hello;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/hello")
	@Operation(summary = "Saluta una persona", description = "Restituisce un saluto per il nome indicato.")
	public Saluto hello(@Parameter(example = "Anna") @RequestParam(defaultValue = "world") String nome) {
		return new Saluto("Hello " + nome);
	}

	@GetMapping("/arrivederci")
	@Operation(summary = "Congeda una persona", description = "Restituisce un saluto di congedo per il nome indicato.")
	public Saluto arrivederci(@RequestParam(defaultValue = "world") String nome) {
		return new Saluto("Arrivederci, " + nome + "!");
	}

	public record Saluto(String messaggio) {
	}

}
