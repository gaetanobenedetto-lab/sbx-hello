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
	void salutaPerNome() throws Exception {
		mvc.perform(get("/hello").param("nome", "Anna"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.messaggio").value("Hello Sbagliato"));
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

}
