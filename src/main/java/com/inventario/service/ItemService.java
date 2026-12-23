package com.inventario.service;

import com.inventario.dto.ItemRequestDTO;
import com.inventario.dto.ItemResponseDTO;
import com.inventario.dto.MarcaDTO;
import com.inventario.dto.TipoItemDTO;
import com.inventario.mapper.CatalogoMapper;
import com.inventario.mapper.ItemMapper;
import com.inventario.model.Item;
import com.inventario.model.Marca;
import com.inventario.repository.ItemRepository;
import com.inventario.repository.MarcaRepository;
import com.inventario.repository.TipoItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;
    private final MarcaRepository marcaRepository;
    private final TipoItemRepository tipoItemRepository;
    private final GoogleDriveService driveService;
    private final ItemMapper itemMapper;
    private final CatalogoMapper catalogoMapper;

    @Transactional(readOnly = true)
    public List<ItemResponseDTO> listarItems(String tipo) {
        List<Item> items = (tipo != null && !tipo.isBlank())
                ? itemRepository.findByTipo(tipo)
                : itemRepository.findAll();

        return items.stream()
                .map(itemMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<ItemResponseDTO> obtenerItem(Long id) {
        return itemRepository.findById(id)
                .map(itemMapper::toResponseDTO);
    }

    @Transactional
    public ItemResponseDTO crearItem(ItemRequestDTO request) {
        Marca marca = marcaRepository.findById(request.idMarca())
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con ID: " + request.idMarca()));

        Item item = itemMapper.toEntity(request);
        item.setMarca(marca);

        Item guardado = itemRepository.save(item);
        return itemMapper.toResponseDTO(guardado);
    }

    @Transactional
    public ItemResponseDTO actualizarItem(Long id, ItemRequestDTO request) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado con ID: " + id));

        Marca marca = marcaRepository.findById(request.idMarca())
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con ID: " + request.idMarca()));

        itemMapper.updateEntityFromDto(request, item);
        item.setMarca(marca);

        // Limpiamos subentidades si el artículo cambia de tipo
        if (request.guitarra() == null) item.setGuitarra(null);
        if (request.amplificador() == null) item.setAmplificador(null);
        if (request.pedal() == null) item.setPedal(null);
        if (request.cable() == null) item.setCable(null);

        Item actualizado = itemRepository.save(item);
        return itemMapper.toResponseDTO(actualizado);
    }

    @Transactional
    public void eliminarItem(Long id) throws IOException {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado con ID: " + id));

        driveService.deleteItemFolder(id);
        itemRepository.delete(item);
    }

    // --- Métodos de Catálogo (Marcas y Tipos) ---

    @Transactional(readOnly = true)
    public List<MarcaDTO> listarMarcas() {
        return marcaRepository.findAll().stream()
                .map(catalogoMapper::toMarcaDTO)
                .toList();
    }

    @Transactional
    public MarcaDTO crearMarca(MarcaDTO marcaDto) {
        Marca marca = catalogoMapper.toMarcaEntity(marcaDto);
        return catalogoMapper.toMarcaDTO(marcaRepository.save(marca));
    }

    @Transactional(readOnly = true)
    public List<TipoItemDTO> listarTipos() {
        return tipoItemRepository.findAll().stream()
                .map(catalogoMapper::toTipoItemDTO)
                .toList();
    }
}