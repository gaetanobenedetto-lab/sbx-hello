package it.esempio.hello;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(HelloController.class)
class HelloControllerTests {

	@Autowired
	private MockMvc mvc;

	@Test
	void salutaIlMondo() throws Exception {
		mvc.perform(get("/hello"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Hello world"));
	}

	@Test
	void salutaInItaliano() throws Exception {
		mvc.perform(get("/hello").param("nome", "Anna").param("lingua", "it"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Ciao Anna"));
	}

	@Test
	void salutaInInglese() throws Exception {
		mvc.perform(get("/hello").param("nome", "Anna").param("lingua", "en"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Hello Anna"));
	}

	@Test
	void linguaVuotaUsaInglese() throws Exception {
		mvc.perform(get("/hello").param("nome", "Anna").param("lingua", ""))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Hello Anna"));
	}

	@Test
	void nomeMancanteInItalianoUsaWorld() throws Exception {
		mvc.perform(get("/hello").param("lingua", "it"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Ciao world"));
	}

	@Test
	void nomeVuotoInItalianoUsaWorld() throws Exception {
		mvc.perform(get("/hello").param("nome", "").param("lingua", "it"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Ciao world"));
	}

	@Test
	void regoleNomeValgonoAncheInItaliano() throws Exception {
		mvc.perform(get("/hello").param("nome", "   ").param("lingua", "it"))
			.andExpect(status().isBadRequest());
		String nome = "a".repeat(50);
		mvc.perform(get("/hello").param("nome", nome).param("lingua", "it"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Ciao " + nome));
		mvc.perform(get("/hello").param("nome", "a".repeat(51)).param("lingua", "it"))
			.andExpect(status().isBadRequest());
	}

	@Test
	void rifiutaLingueNonAmmesse() throws Exception {
		mvc.perform(get("/hello").param("lingua", "IT")).andExpect(status().isBadRequest());
		mvc.perform(get("/hello").param("lingua", "fr")).andExpect(status().isBadRequest());
		mvc.perform(get("/hello").param("lingua", "   ")).andExpect(status().isBadRequest());
	}

	@Test
	void linguaNonInfluisceSugliAltriEndpoint() throws Exception {
		mvc.perform(get("/arrivederci").param("lingua", "it"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Arrivederci, world!"));
	}

	@Test
	void parametroNomeVuotoContinuaAUsareWorldInTuttiGliEndpoint() throws Exception {
		mvc.perform(get("/hello").param("nome", ""))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Hello world"));
		mvc.perform(get("/arrivederci").param("nome", ""))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Arrivederci, world!"));
		mvc.perform(get("/buongiorno").param("nome", ""))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Buongiorno, world!"));
		mvc.perform(get("/buonasera").param("nome", ""))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Buonasera, world!"));
	}

	@Test
	void rifiutaNomeCompostoSoloDaSpaziInTuttiGliEndpoint() throws Exception {
		mvc.perform(get("/hello").param("nome", "   ")).andExpect(status().isBadRequest());
		mvc.perform(get("/arrivederci").param("nome", "   ")).andExpect(status().isBadRequest());
		mvc.perform(get("/buongiorno").param("nome", "   ")).andExpect(status().isBadRequest());
		mvc.perform(get("/buonasera").param("nome", "   ")).andExpect(status().isBadRequest());
	}

	@Test
	void salutaPerNome() throws Exception {
		mvc.perform(get("/hello").param("nome", "Anna"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Hello Anna"));
	}

	@Test
	void helloAccettaNomeDiCinquantaCaratteri() throws Exception {
		String nome = "a".repeat(50);
		mvc.perform(get("/hello").param("nome", nome))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Hello " + nome));
	}

	@Test
	void helloRifiutaNomeDiCinquantunoCaratteri() throws Exception {
		mvc.perform(get("/hello").param("nome", "a".repeat(51)))
			.andExpect(status().isBadRequest());
	}

	@Test
	void congedaPerNome() throws Exception {
		mvc.perform(get("/arrivederci").param("nome", "Anna"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Arrivederci, Anna!"));
	}

	@Test
	void congedaIlMondoSenzaNome() throws Exception {
		mvc.perform(get("/arrivederci"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Arrivederci, world!"));
	}

	@Test
	void arrivederciAccettaNomeDiCinquantaCaratteri() throws Exception {
		String nome = "a".repeat(50);
		mvc.perform(get("/arrivederci").param("nome", nome))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Arrivederci, " + nome + "!"));
	}

	@Test
	void arrivederciRifiutaNomeDiCinquantunoCaratteri() throws Exception {
		mvc.perform(get("/arrivederci").param("nome", "a".repeat(51)))
			.andExpect(status().isBadRequest());
	}

	@Test
	void auguraBuongiornoPerNome() throws Exception {
		mvc.perform(get("/buongiorno").param("nome", "Anna"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Buongiorno, Anna!"));
	}

	@Test
	void auguraBuongiornoAlMondoSenzaNome() throws Exception {
		mvc.perform(get("/buongiorno"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Buongiorno, world!"));
	}

	@Test
	void auguraBuonaseraPerNome() throws Exception {
		mvc.perform(get("/buonasera").param("nome", "Anna"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Buonasera, Anna!"));
	}

	@Test
	void auguraBuonaseraAlMondoSenzaNome() throws Exception {
		mvc.perform(get("/buonasera"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Buonasera, world!"));
	}

	@Test
	void buonaseraAccettaNomeDiCinquantaCaratteri() throws Exception {
		String nome = "a".repeat(50);
		mvc.perform(get("/buonasera").param("nome", nome))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Buonasera, " + nome + "!"));
	}

	@Test
	void buonaseraRifiutaNomeDiCinquantunoCaratteri() throws Exception {
		mvc.perform(get("/buonasera").param("nome", "a".repeat(51)))
			.andExpect(status().isBadRequest());
	}

	@Test
	void accettaNomeDiCinquantaCaratteri() throws Exception {
		String nome = "a".repeat(50);
		mvc.perform(get("/buongiorno").param("nome", nome))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Buongiorno, " + nome + "!"));
	}

	@Test
	void rifiutaNomeDiOltreCinquantaCaratteri() throws Exception {
		mvc.perform(get("/buongiorno").param("nome", "a".repeat(51)))
			.andExpect(status().isBadRequest());
	}

}
