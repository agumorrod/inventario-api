package com.inventario.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;

public record FotoResponseDTO(
        Long idFoto,
        String nombre,
        String comentario,
        String urlImagen,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
        OffsetDateTime creado
) {}