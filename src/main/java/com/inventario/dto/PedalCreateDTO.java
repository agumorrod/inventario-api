package com.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PedalCreateDTO(
        @NotNull(message = "El ID de marca es obligatorio")
        Long idMarca,

        String nombreItem,

        @NotBlank(message = "El modelo del pedal es obligatorio")
        String modelo,

        @NotBlank(message = "El tipo de efecto es obligatorio")
        String tipoEfecto,

        @NotNull(message = "Debe indicar si es mono")
        Boolean mono,

        @NotNull(message = "Debe indicar si es estéreo")
        Boolean estereo,

        @NotNull(message = "Debe indicar si admite pilas")
        Boolean admitePilas,

        String comentario
) {}