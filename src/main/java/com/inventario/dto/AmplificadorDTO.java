package com.inventario.dto;

public record AmplificadorDTO(
        String nombre,
        String modelo,
        Integer canales,
        Boolean transistores,
        Boolean valvulas,
        Boolean footswitch,
        Boolean loopEfectos,
        Boolean reverb,
        String comentarios
) {}