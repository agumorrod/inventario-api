package com.inventario.dto;

public record PedalDTO(
        String modelo,
        String tipoEfecto,
        Boolean mono,
        Boolean estereo,
        Boolean admitePilas,
        String comentario
) {}