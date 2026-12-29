package it.esempio.hello;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class HelloController {

	@GetMapping("/hello")
	@Operation(summary = "Saluta una persona", description = "Restituisce un saluto per il nome indicato.")
	public Saluto hello(@Parameter(example = "Anna", schema = @Schema(defaultValue = "world"))
		@RequestParam(defaultValue = "world") String nome,
		@Parameter(description = "Lingua del saluto", schema = @Schema(allowableValues = { "it", "en" }, defaultValue = "en"))
		@RequestParam(defaultValue = "en") String lingua) {
		validaNome(nome);
		return switch (lingua) {
			case "it" -> new Saluto("Ciao " + nome);
			case "en" -> new Saluto("Hello " + nome);
			default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
				"La lingua deve essere 'it' o 'en'.");
		};
	}

	@GetMapping("/arrivederci")
	@Operation(summary = "Congeda una persona", description = "Restituisce un saluto di congedo per il nome indicato.")
	public Saluto arrivederci(@Parameter(example = "Anna", schema = @Schema(defaultValue = "world"))
		@RequestParam(defaultValue = "world") String nome) {
		validaNome(nome);
		return new Saluto("Arrivederci, " + nome + "!");
	}

	@GetMapping("/buongiorno")
	@Operation(summary = "Augura il buongiorno a una persona",
		description = "Restituisce un messaggio di buongiorno per il nome indicato.")
	public Saluto buongiorno(@Parameter(example = "Anna", schema = @Schema(defaultValue = "world"))
		@RequestParam(defaultValue = "world") String nome) {
		validaNome(nome);
		return new Saluto("Buongiorno, " + nome + "!");
	}

	@GetMapping("/buonasera")
	@Operation(summary = "Augura la buonasera a una persona",
		description = "Restituisce un messaggio di buonasera per il nome indicato.")
	public Saluto buonasera(@Parameter(example = "Anna", schema = @Schema(defaultValue = "world"))
		@RequestParam(defaultValue = "world") String nome) {
		validaNome(nome);
		return new Saluto("Buonasera, " + nome + "!");
	}

	private void validaNome(String nome) {
		if (nome.isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Il nome non può essere composto solo da spazi.");
		}
		if (nome.length() > 50) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Il nome non può superare 50 caratteri.");
		}
	}

	public record Saluto(String messaggio) {
	}

}
