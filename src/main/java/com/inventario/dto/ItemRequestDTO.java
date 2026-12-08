package com.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ItemRequestDTO(
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,

        @NotBlank(message = "El tipo es obligatorio")
        String tipo,

        @NotNull(message = "El ID de marca es obligatorio")
        Long idMarca,

        GuitarraDTO guitarra,
        AmplificadorDTO amplificador,
        PedalDTO pedal,
        CableDTO cable
) {}
