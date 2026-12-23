package com.inventario.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;

public record CableResponseDTO(
        Long idCable,
        Integer longitudCm,
        Integer longitudM,
        Boolean mono,
        Boolean estereo,
        Boolean trs,
        Boolean usb,
        Boolean usbC,
        String comentario,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
        OffsetDateTime creado
) {}