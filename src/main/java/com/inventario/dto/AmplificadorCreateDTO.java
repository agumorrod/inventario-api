package com.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AmplificadorCreateDTO(
        @NotNull(message = "El ID de marca es obligatorio")
        Long idMarca,

        @NotBlank(message = "El nombre del amplificador es obligatorio")
        String nombre,

        @NotBlank(message = "El modelo del amplificador es obligatorio")
        String modelo,

        @NotNull(message = "La potencia es obligatoria")
        Integer potencia,

        Integer impedancia,

        @NotBlank(message = "El altavoz es obligatorio")
        String altavoz,

        @NotNull(message = "El número de canales es obligatorio")
        Integer canales,

        Boolean transistores,
        Boolean valvulas,
        Boolean footswitch,
        Boolean loopEfectos,
        Boolean reverb,
        String comentarios
) {}