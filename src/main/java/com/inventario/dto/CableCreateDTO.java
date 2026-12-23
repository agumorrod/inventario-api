package com.inventario.dto;

import jakarta.validation.constraints.NotNull;

public record CableCreateDTO(
        @NotNull(message = "El ID de marca es obligatorio")
        Long idMarca,

        String nombreItem,
        Integer longitudCm,
        Integer longitudM,
        Boolean mono,
        Boolean estereo,
        Boolean trs,
        Boolean usb,
        Boolean usbC,
        String comentario
) {}