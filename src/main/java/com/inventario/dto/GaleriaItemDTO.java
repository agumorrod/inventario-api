package com.inventario.dto;

import java.util.List;

public record GaleriaItemDTO(
        Long idItem,
        String nombreItem,
        String tipo,
        String marca,
        FotoResponseDTO fotoPrincipal,
        List<FotoResponseDTO> galeria
) {}