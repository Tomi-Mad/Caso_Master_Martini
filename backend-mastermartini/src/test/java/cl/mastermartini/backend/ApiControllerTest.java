package cl.mastermartini.backend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiControllerTest {
    @Autowired private MockMvc mvc;

    @Test void healthRespondeOk() throws Exception {
        mvc.perform(get("/api/health")).andExpect(status().isOk()).andExpect(jsonPath("$.estado").value("OK"));
    }

    @Test void productosDevuelveListado() throws Exception {
        mvc.perform(get("/api/productos")).andExpect(status().isOk())
            .andExpect(jsonPath("$.servicio").value("productos"))
            .andExpect(jsonPath("$.datos[0].nombre").value("Gran Master Hoja"));
    }

    @Test void recetasDevuelveListado() throws Exception {
        mvc.perform(get("/api/recetas")).andExpect(status().isOk())
            .andExpect(jsonPath("$.servicio").value("recetas"))
            .andExpect(jsonPath("$.datos[0].nombre").value("Croissants de mantequilla"));
    }
}
