package com.inventario.dto;

public record GuitarraDTO(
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