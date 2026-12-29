package it.esempio.hello;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SbxHelloApplicationTests {

	@Autowired
	private MockMvc mvc;

	@Test
	void contextLoads() {
	}

	@Test
	void documentaEndpointHello() throws Exception {
		mvc.perform(get("/v3/api-docs"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.info.title").value("API di saluto"))
			.andExpect(jsonPath("$.info.version").value("1.0"))
			.andExpect(jsonPath("$.info.description")
				.value("API per ottenere saluti personalizzati."))
			.andExpect(jsonPath("$.paths['/hello']").exists())
			.andExpect(jsonPath("$.paths['/hello'].get.description")
				.value("Restituisce un saluto per il nome indicato."))
			.andExpect(jsonPath("$.paths['/hello'].get.parameters[0].name")
				.value("nome"))
			.andExpect(jsonPath("$.paths['/hello'].get.parameters[0].example")
				.value("Anna"))
			.andExpect(jsonPath("$.paths['/hello'].get.parameters[0].schema.default")
				.value("world"))
			.andExpect(jsonPath("$.paths['/hello'].get.parameters[1].name")
				.value("lingua"))
			.andExpect(jsonPath("$.paths['/hello'].get.parameters[1].schema.enum[0]")
				.value("it"))
			.andExpect(jsonPath("$.paths['/hello'].get.parameters[1].schema.enum[1]")
				.value("en"))
			.andExpect(jsonPath("$.paths['/hello'].get.parameters[1].schema.default")
				.value("en"));
	}

	@Test
	void documentaEndpointArrivederci() throws Exception {
		mvc.perform(get("/v3/api-docs"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.paths['/arrivederci']").exists())
			.andExpect(jsonPath("$.paths['/arrivederci'].get.summary")
				.value("Congeda una persona"))
			.andExpect(jsonPath("$.paths['/arrivederci'].get.description")
				.value("Restituisce un saluto di congedo per il nome indicato."))
			.andExpect(jsonPath("$.paths['/arrivederci'].get.parameters.length()")
				.value(1))
			.andExpect(jsonPath("$.paths['/arrivederci'].get.parameters[0].schema.default")
				.value("world"));
	}

	@Test
	void documentaEndpointBuongiorno() throws Exception {
		mvc.perform(get("/v3/api-docs"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.paths['/buongiorno'].get.summary")
				.value("Augura il buongiorno a una persona"))
			.andExpect(jsonPath("$.paths['/buongiorno'].get.description")
				.value("Restituisce un messaggio di buongiorno per il nome indicato."))
			.andExpect(jsonPath("$.paths['/buongiorno'].get.parameters.length()")
				.value(1))
			.andExpect(jsonPath("$.paths['/buongiorno'].get.parameters[0].schema.default")
				.value("world"));
	}

	@Test
	void documentaEndpointBuonasera() throws Exception {
		mvc.perform(get("/v3/api-docs"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.paths['/buonasera'].get.summary")
				.value("Augura la buonasera a una persona"))
			.andExpect(jsonPath("$.paths['/buonasera'].get.description")
				.value("Restituisce un messaggio di buonasera per il nome indicato."))
			.andExpect(jsonPath("$.paths['/buonasera'].get.parameters.length()")
				.value(1))
			.andExpect(jsonPath("$.paths['/buonasera'].get.parameters[0].schema.default")
				.value("world"));
	}

}
