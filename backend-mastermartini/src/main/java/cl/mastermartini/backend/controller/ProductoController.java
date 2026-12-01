package cl.mastermartini.backend.controller;

import cl.mastermartini.backend.model.ProductoDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final List<ProductoDto> productos = List.of(
        new ProductoDto(1, "Gran Master Hoja", "Panadería y Pastelería", "Margarina para masas laminadas y hojaldres."),
        new ProductoDto(2, "Bravo Crem", "Panadería y Pastelería", "Crema vegetal para batir, rellenos y decoraciones."),
        new ProductoDto(3, "Caravella", "Chocolatería", "Coberturas sucedáneas para aplicaciones de repostería."),
        new ProductoDto(4, "Ariba", "Chocolatería", "Chocolate para elaboraciones profesionales.")
    );

    @GetMapping
    public Map<String, Object> listar() {
        return Map.of("servicio", "productos", "total", productos.size(), "datos", productos);
    }
}
