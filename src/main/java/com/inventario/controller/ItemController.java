package com.inventario.controller;

import com.inventario.dto.*;
import com.inventario.mapper.CatalogoMapper;
import com.inventario.mapper.ItemMapper;
import com.inventario.model.*;
import com.inventario.repository.*;
import com.inventario.service.GoogleDriveService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
@Tag(name = "Inventario", description = "Gestión de equipamiento musical")
public class ItemController {

    private final ItemRepository itemRepository;
    private final MarcaRepository marcaRepository;
    private final TipoItemRepository tipoItemRepository;
    private final GoogleDriveService driveService;
    private final ItemMapper itemMapper;
    private final CatalogoMapper catalogoMapper;

    @Operation(summary = "Listar todos los items", description = "Permite filtrar opcionalmente por tipo (Guitarra, Pedal, Amplificador, Cable)")
    @GetMapping
    @Transactional(readOnly = true)
    public List<ItemResponseDTO> listarItems(@RequestParam(required = false) String tipo) {
        List<Item> items = (tipo != null && !tipo.isBlank())
                ? itemRepository.findByTipo(tipo)
                : itemRepository.findAll();

        return items.stream()
                .map(itemMapper::toResponseDTO)
                .toList();
    }

    @Operation(summary = "Obtener detalle de un item por ID")
    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<ItemResponseDTO> obtenerItem(@PathVariable Long id) {
        return itemRepository.findById(id)
                .map(itemMapper::toResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear un nuevo item")
    @PostMapping
    public ResponseEntity<ItemResponseDTO> crearItem(@Valid @RequestBody ItemRequestDTO request) {
        Marca marca = marcaRepository.findById(request.idMarca())
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con ID: " + request.idMarca()));

        Item item = itemMapper.toEntity(request);
        item.setMarca(marca);

        Item guardado = itemRepository.save(item);
        return ResponseEntity.ok(itemMapper.toResponseDTO(guardado));
    }

    @Operation(summary = "Eliminar un item completo y su carpeta Item_X en Drive")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarItem(@PathVariable Long id) throws IOException {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado"));

        driveService.deleteItemFolder(id);
        itemRepository.delete(item);

        return ResponseEntity.noContent().build();
    }

    // --- Endpoints auxiliares para combos del Frontend ---
    @Operation(summary = "Listar marcas disponibles")
    @GetMapping("/marcas")
    @Transactional(readOnly = true)
    public List<MarcaDTO> listarMarcas() {
        return marcaRepository.findAll().stream()
                .map(catalogoMapper::toMarcaDTO)
                .toList();
    }

    @Operation(summary = "Crear una nueva marca")
    @PostMapping("/marcas")
    public MarcaDTO crearMarca(@RequestBody MarcaDTO marcaDto) {
        Marca marca = catalogoMapper.toMarcaEntity(marcaDto);
        return catalogoMapper.toMarcaDTO(marcaRepository.save(marca));
    }

    @Operation(summary = "Listar tipos de item")
    @GetMapping("/tipos")
    @Transactional(readOnly = true)
    public List<TipoItemDTO> listarTipos() {
        return tipoItemRepository.findAll().stream()
                .map(catalogoMapper::toTipoItemDTO)
                .toList();
    }
}