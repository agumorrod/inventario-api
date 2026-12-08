package com.inventario.dto;

public record CableDTO(
        Integer longitudCm,
        Integer longitudM,
        Boolean mono,
        Boolean estereo,
        Boolean trs,
        Boolean usb,
        Boolean usbC,
        String comentario
) {}