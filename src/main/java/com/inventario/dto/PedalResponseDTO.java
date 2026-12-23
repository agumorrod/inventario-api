package com.inventario.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;

public record PedalResponseDTO(
        Long idPedal,
        String modelo,
        String tipoEfecto,
        Boolean mono,
        Boolean estereo,
        Boolean admitePilas,
        String comentario,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
        OffsetDateTime creado
) {}