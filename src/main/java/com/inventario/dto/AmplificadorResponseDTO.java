package com.inventario.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;

public record AmplificadorResponseDTO(
        Long idAmplificador,
        String nombre,
        String modelo,
        Integer potencia,
        Integer impedancia,
        String altavoz,
        Integer canales,
        Boolean transistores,
        Boolean valvulas,
        Boolean footswitch,
        Boolean loopEfectos,
        Boolean reverb,
        String comentarios,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
        OffsetDateTime creado
) {}