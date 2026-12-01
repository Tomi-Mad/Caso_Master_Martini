package cl.mastermartini.backend.model;

import java.util.List;

public record RecetaDto(int id, String nombre, String categoria, int tiempoMinutos,
                        String descripcion, List<String> ingredientes) { }
