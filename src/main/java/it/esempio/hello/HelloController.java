package it.esempio.hello;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class HelloController {

	@GetMapping("/hello")
	@Operation(summary = "Saluta una persona", description = "Restituisce un saluto per il nome indicato.")
	public Saluto hello(@Parameter(example = "Anna") @RequestParam(required = false) String nome) {
		nome = nomeValido(nome);
		return new Saluto("Hello " + nome);
	}

	@GetMapping("/arrivederci")
	@Operation(summary = "Congeda una persona", description = "Restituisce un saluto di congedo per il nome indicato.")
	public Saluto arrivederci(@RequestParam(required = false) String nome) {
		nome = nomeValido(nome);
		return new Saluto("Arrivederci, " + nome + "!");
	}

	@GetMapping("/buongiorno")
	@Operation(summary = "Augura il buongiorno a una persona",
		description = "Restituisce un messaggio di buongiorno per il nome indicato.")
	public Saluto buongiorno(@Parameter(example = "Anna") @RequestParam(required = false) String nome) {
		nome = nomeValido(nome);
		return new Saluto("Buongiorno, " + nome + "!");
	}

	@GetMapping("/buonasera")
	@Operation(summary = "Augura la buonasera a una persona",
		description = "Restituisce un messaggio di buonasera per il nome indicato.")
	public Saluto buonasera(@Parameter(example = "Anna") @RequestParam(required = false) String nome) {
		nome = nomeValido(nome);
		return new Saluto("Buonasera, " + nome + "!");
	}

	private String nomeValido(String nome) {
		if (nome == null) {
			return "world";
		}
		if (nome.isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Il nome non può essere vuoto.");
		}
		if (nome.length() > 50) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Il nome non può superare 50 caratteri.");
		}
		return nome;
	}

	public record Saluto(String messaggio) {
	}

}
