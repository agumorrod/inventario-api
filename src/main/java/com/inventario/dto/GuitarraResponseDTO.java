package com.inventario.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;

public record GuitarraResponseDTO(
        Long idGuitarra,
        String numeroSerie,
        String modelo,
        Double radioMastil,
        String maderaMastil,
        String maderaCuerpo,
        String pastillas,
        String pastillasConfiguracion,
        String pastillasComentarios,
        Boolean afinadoresBloqueo,
        String comentarios,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
        OffsetDateTime creado
) {}