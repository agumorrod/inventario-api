package com.inventario.mapper;

import com.inventario.dto.MarcaDTO;
import com.inventario.dto.TipoItemDTO;
import com.inventario.model.Marca;
import com.inventario.model.TipoItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CatalogoMapper {

    MarcaDTO toMarcaDTO(Marca marca);

    @Mapping(target = "idMarca", ignore = true)
    @Mapping(target = "creado", ignore = true)
    Marca toMarcaEntity(MarcaDTO dto);

    TipoItemDTO toTipoItemDTO(TipoItem tipoItem);
}