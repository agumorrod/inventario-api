package com.inventario.mapper;

import com.inventario.dto.*;
import com.inventario.model.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CatalogoMapper.class})
public interface ItemMapper {

    // --- ENTIDAD -> RESPONSE DTO ---
    ItemResponseDTO toResponseDTO(Item item);

    @Mapping(target = "urlImagen", expression = "java(\"/api/items/fotos/\" + foto.getIdFoto() + \"/imagen\")")
    FotoResponseDTO toFotoResponseDTO(Foto foto);

    GuitarraDTO toGuitarraDTO(Guitarra guitarra);
    AmplificadorDTO toAmplificadorDTO(Amplificador amplificador);
    PedalDTO toPedalDTO(Pedal pedal);
    CableDTO toCableDTO(Cable cable);

    // --- REQUEST DTO -> ENTIDAD (Para guardar en BD) ---
    @Mapping(target = "idItem", ignore = true)
    @Mapping(target = "creado", ignore = true)
    @Mapping(target = "marca", ignore = true) // Se asigna en el controlador/servicio buscando por idMarca
    @Mapping(target = "fotos", ignore = true)
    Item toEntity(ItemRequestDTO dto);

    @Mapping(target = "idGuitarra", ignore = true)
    @Mapping(target = "creado", ignore = true)
    Guitarra toGuitarraEntity(GuitarraDTO dto);

    @Mapping(target = "idAmplificador", ignore = true)
    @Mapping(target = "creado", ignore = true)
    Amplificador toAmplificadorEntity(AmplificadorDTO dto);

    @Mapping(target = "idPedal", ignore = true)
    @Mapping(target = "creado", ignore = true)
    Pedal toPedalEntity(PedalDTO dto);

    @Mapping(target = "idCable", ignore = true)
    @Mapping(target = "creado", ignore = true)
    Cable toCableEntity(CableDTO dto);
}