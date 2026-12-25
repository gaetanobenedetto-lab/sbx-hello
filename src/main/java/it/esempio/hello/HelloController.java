package it.esempio.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/hello")
	public Saluto hello(@RequestParam(defaultValue = "world") String nome) {
		return new Saluto("Hello " + nome);
	}

	public record Saluto(String messaggio) {
	}

}
