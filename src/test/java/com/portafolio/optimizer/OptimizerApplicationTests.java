package com.portafolio.optimizer;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Pruebas integrales del endpoint /optimizar usando MockMvc.
 * Importante: el servicio debe usar DP 2D para reconstrucción correcta.
 */
@SpringBootTest
@AutoConfigureMockMvc
class OptimizeControllerTest {

	@Autowired
	MockMvc mvc;

	@Test
	void casoExito1() throws Exception {
		// cap=10000 -> Óptimo: C + D + E (peso=9500, ganancia=8300)
		String json = """
        {
          "capacidad": 10000,
          "objetos": [
            {"nombre":"Fondo_A","peso":2000,"ganancia":1500},
            {"nombre":"Fondo_B","peso":4000,"ganancia":3500},
            {"nombre":"Fondo_C","peso":5000,"ganancia":4000},
            {"nombre":"Fondo_D","peso":3000,"ganancia":2500},
            {"nombre":"Fondo_E","peso":1500,"ganancia":1800}
          ]
        }
        """;

		mvc.perform(post("/optimizar")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.seleccionados",
						containsInAnyOrder("Fondo_C","Fondo_D","Fondo_E")))
				.andExpect(jsonPath("$.ganancia_total").value(8300))
				.andExpect(jsonPath("$.peso_total").value(9500));
	}

	@Test
	void casoExito2() throws Exception {
		// cap=8000 -> Óptimo: X + Y + Z + Q (peso=8000, ganancia=7000)
		String json = """
        {
          "capacidad": 8000,
          "objetos": [
            {"nombre":"Acción_X","peso":1000,"ganancia":800},
            {"nombre":"Acción_Y","peso":2500,"ganancia":2200},
            {"nombre":"Acción_Z","peso":3000,"ganancia":2800},
            {"nombre":"Bono_P","peso":4000,"ganancia":3000},
            {"nombre":"Bono_Q","peso":1500,"ganancia":1200}
          ]
        }
        """;

		mvc.perform(post("/optimizar")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.seleccionados",
						containsInAnyOrder("Acción_X","Acción_Y","Acción_Z","Bono_Q")))
				.andExpect(jsonPath("$.ganancia_total").value(7000))
				.andExpect(jsonPath("$.peso_total").value(8000));
	}

	@Test
	void casoExito3() throws Exception {
		// cap=5000 -> Óptimo: Cripto_1 + Cripto_2 + ETF_2 + ETF_1 (peso=4800, ganancia=4800)
		String json = """
        {
          "capacidad": 5000,
          "objetos": [
            {"nombre":"Cripto_1","peso":500,"ganancia":700},
            {"nombre":"Cripto_2","peso":800,"ganancia":1000},
            {"nombre":"ETF_1","peso":1500,"ganancia":1300},
            {"nombre":"ETF_2","peso":2000,"ganancia":1800},
            {"nombre":"NFT_Alpha","peso":3000,"ganancia":2500}
          ]
        }
        """;

		mvc.perform(post("/optimizar")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.seleccionados",
						containsInAnyOrder("Cripto_1","Cripto_2","ETF_2","ETF_1")))
				.andExpect(jsonPath("$.ganancia_total").value(4800))
				.andExpect(jsonPath("$.peso_total").value(4800)); // corregido
	}

	@Test
	void capacidadCero() throws Exception {
		String json = """
        { "capacidad": 0, "objetos": [ { "nombre":"X", "peso":1, "ganancia":1 } ] }
        """;

		mvc.perform(post("/optimizar")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.seleccionados").isArray())
				.andExpect(jsonPath("$.ganancia_total").value(0))
				.andExpect(jsonPath("$.peso_total").value(0));
	}

	@Test
	void nombresDuplicados() throws Exception {
		String json = """
        {
          "capacidad": 10,
          "objetos": [
            { "nombre":"X", "peso":1, "ganancia":1 },
            { "nombre":"X", "peso":2, "ganancia":2 }
          ]
        }
        """;

		mvc.perform(post("/optimizar")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest());
	}
}
