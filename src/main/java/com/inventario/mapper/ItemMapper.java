package com.inventario.mapper;

import com.inventario.dto.*;
import com.inventario.model.*;

import java.util.Comparator;
import java.util.List;

import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {
        CatalogoMapper.class }, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ItemMapper {

    // --- ITEM ---
    ItemResponseDTO toResponseDTO(Item item);

    @Mapping(target = "urlImagen", expression = "java(\"/api/items/fotos/\" + foto.getIdFoto() + \"/imagen\")")
    FotoResponseDTO toFotoResponseDTO(Foto foto);

    @Mapping(target = "idItem", ignore = true)
    @Mapping(target = "creado", ignore = true)
    @Mapping(target = "marca", ignore = true)
    @Mapping(target = "fotos", ignore = true)
    Item toEntity(ItemRequestDTO dto);

    @Mapping(target = "idItem", ignore = true)
    @Mapping(target = "creado", ignore = true)
    @Mapping(target = "marca", ignore = true)
    @Mapping(target = "fotos", ignore = true)
    void updateEntityFromDto(ItemRequestDTO dto, @MappingTarget Item item);

    // --- GUITARRA ---
    GuitarraDTO toGuitarraDTO(Guitarra guitarra);

    GuitarraResponseDTO toGuitarraResponseDTO(Guitarra guitarra);

    @Mapping(target = "idGuitarra", ignore = true)
    @Mapping(target = "creado", ignore = true)
    Guitarra toGuitarraEntity(GuitarraDTO dto);

    @Mapping(target = "idGuitarra", ignore = true)
    @Mapping(target = "creado", ignore = true)
    void updateGuitarraFromDto(GuitarraDTO dto, @MappingTarget Guitarra guitarra);

    // --- AMPLIFICADOR ---
    AmplificadorDTO toAmplificadorDTO(Amplificador amplificador);

    AmplificadorResponseDTO toAmplificadorResponseDTO(Amplificador amplificador);

    @Mapping(target = "idAmplificador", ignore = true)
    @Mapping(target = "creado", ignore = true)
    @Mapping(target = "transistores", defaultValue = "true")
    @Mapping(target = "valvulas", defaultValue = "false")
    @Mapping(target = "footswitch", defaultValue = "false")
    @Mapping(target = "loopEfectos", defaultValue = "false")
    @Mapping(target = "reverb", defaultValue = "false")
    Amplificador toAmplificadorEntity(AmplificadorDTO dto);

    @Mapping(target = "idAmplificador", ignore = true)
    @Mapping(target = "creado", ignore = true)
    void updateAmplificadorFromDto(AmplificadorDTO dto, @MappingTarget Amplificador amplificador);

    // --- PEDAL ---
    PedalDTO toPedalDTO(Pedal pedal);

    PedalResponseDTO toPedalResponseDTO(Pedal pedal);

    @Mapping(target = "idPedal", ignore = true)
    @Mapping(target = "creado", ignore = true)
    Pedal toPedalEntity(PedalDTO dto);

    @Mapping(target = "idPedal", ignore = true)
    @Mapping(target = "creado", ignore = true)
    void updatePedalFromDto(PedalDTO dto, @MappingTarget Pedal pedal);

    // --- CABLE ---
    CableDTO toCableDTO(Cable cable);

    CableResponseDTO toCableResponseDTO(Cable cable);

    @Mapping(target = "idCable", ignore = true)
    @Mapping(target = "creado", ignore = true)
    @Mapping(target = "mono", defaultValue = "false")
    @Mapping(target = "estereo", defaultValue = "false")
    @Mapping(target = "trs", defaultValue = "false")
    @Mapping(target = "usb", defaultValue = "false")
    @Mapping(target = "usbC", defaultValue = "false")
    Cable toCableEntity(CableDTO dto);

    @Mapping(target = "idCable", ignore = true)
    @Mapping(target = "creado", ignore = true)
    void updateCableFromDto(CableDTO dto, @MappingTarget Cable cable);

    // --- CREATE / UPDATE DIRECTO DE SUBENTIDADES ---
    @Mapping(target = "idGuitarra", ignore = true)
    @Mapping(target = "creado", ignore = true)
    Guitarra toGuitarraEntity(GuitarraCreateDTO dto);

    @Mapping(target = "idGuitarra", ignore = true)
    @Mapping(target = "creado", ignore = true)
    void updateGuitarraFromDto(GuitarraCreateDTO dto, @MappingTarget Guitarra guitarra);

    @Mapping(target = "idAmplificador", ignore = true)
    @Mapping(target = "creado", ignore = true)
    @Mapping(target = "transistores", defaultValue = "true")
    @Mapping(target = "valvulas", defaultValue = "false")
    @Mapping(target = "footswitch", defaultValue = "false")
    @Mapping(target = "loopEfectos", defaultValue = "false")
    @Mapping(target = "reverb", defaultValue = "false")
    Amplificador toAmplificadorEntity(AmplificadorCreateDTO dto);

    @Mapping(target = "idAmplificador", ignore = true)
    @Mapping(target = "creado", ignore = true)
    void updateAmplificadorFromDto(AmplificadorCreateDTO dto, @MappingTarget Amplificador amplificador);

    @Mapping(target = "idPedal", ignore = true)
    @Mapping(target = "creado", ignore = true)
    Pedal toPedalEntity(PedalCreateDTO dto);

    @Mapping(target = "idPedal", ignore = true)
    @Mapping(target = "creado", ignore = true)
    void updatePedalFromDto(PedalCreateDTO dto, @MappingTarget Pedal pedal);

    @Mapping(target = "idCable", ignore = true)
    @Mapping(target = "creado", ignore = true)
    @Mapping(target = "mono", defaultValue = "false")
    @Mapping(target = "estereo", defaultValue = "false")
    @Mapping(target = "trs", defaultValue = "false")
    @Mapping(target = "usb", defaultValue = "false")
    @Mapping(target = "usbC", defaultValue = "false")
    Cable toCableEntity(CableCreateDTO dto);

    @Mapping(target = "idCable", ignore = true)
    @Mapping(target = "creado", ignore = true)
    void updateCableFromDto(CableCreateDTO dto, @MappingTarget Cable cable);

    default List<FotoResponseDTO> mapFotosOrdenadas(List<Foto> fotos) {
        if (fotos == null || fotos.isEmpty()) {
            return List.of();
        }
        return fotos.stream()
                .sorted(Comparator
                        .comparing((Foto f) -> Boolean.TRUE.equals(f.getFavorita())).reversed()
                        .thenComparing(Foto::getIdFoto))
                .map(this::toFotoResponseDTO)
                .toList();
    }

}