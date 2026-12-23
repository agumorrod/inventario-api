package com.inventario.dto;

import jakarta.validation.constraints.Size;

public record FotoUpdateDTO(
        @Size(max = 255, message = "El nombre no puede superar los 255 caracteres")
        String nombre,

        @Size(max = 500, message = "El comentario no puede superar los 500 caracteres")
        String comentario
) {}