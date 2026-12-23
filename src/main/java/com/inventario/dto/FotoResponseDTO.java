package com.inventario.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;

public record FotoResponseDTO(
        Long idFoto,
        String nombre,
        String comentario,
        String urlImagen,
        Boolean favorita,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss", timezone = "Europe/Madrid")
        OffsetDateTime creado
) {}