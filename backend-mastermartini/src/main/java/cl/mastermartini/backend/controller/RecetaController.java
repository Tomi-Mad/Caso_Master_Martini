package cl.mastermartini.backend.controller;

import cl.mastermartini.backend.model.RecetaDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/recetas")
public class RecetaController {
    private final List<RecetaDto> recetas = List.of(
        new RecetaDto(1, "Croissants de mantequilla", "Panadería y Pastelería", 180,
            "Preparación de croissants con masa laminada.", List.of("Harina", "Margarina para hojaldre", "Leche", "Azúcar", "Levadura", "Sal")),
        new RecetaDto(2, "Torta de chocolate", "Chocolatería", 90,
            "Torta de chocolate con cobertura.", List.of("Chocolate", "Harina", "Azúcar", "Huevos", "Mantequilla", "Leche"))
    );

    @GetMapping
    public Map<String, Object> listar() {
        return Map.of("servicio", "recetas", "total", recetas.size(), "datos", recetas);
    }
}
