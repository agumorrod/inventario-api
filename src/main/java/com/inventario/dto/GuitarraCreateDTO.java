package com.inventario.dto;

import jakarta.validation.constraints.NotNull;

public record GuitarraCreateDTO(
        @NotNull(message = "El ID de marca es obligatorio")
        Long idMarca,
        String nombreItem,
        String numeroSerie,
        String modelo,
        Double radioMastil,
        String maderaMastil,
        String maderaCuerpo,
        String pastillas,
        String pastillasConfiguracion,
        String pastillasComentarios,
        Boolean afinadoresBloqueo,
        String comentarios
) {}