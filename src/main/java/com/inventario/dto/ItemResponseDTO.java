package com.inventario.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.OffsetDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ItemResponseDTO(
        Long idItem,
        String nombre,
        String tipo,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
        OffsetDateTime creado,
        MarcaDTO marca,
        GuitarraDTO guitarra,
        AmplificadorDTO amplificador,
        PedalDTO pedal,
        CableDTO cable,
        List<FotoResponseDTO> fotos
) {}