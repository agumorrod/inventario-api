package com.inventario.controller;

import com.inventario.dto.ItemRequestDTO;
import com.inventario.dto.ItemResponseDTO;
import com.inventario.dto.MarcaDTO;
import com.inventario.dto.TipoItemDTO;
import com.inventario.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
@Tag(name = "Inventario", description = "Gestión de equipamiento musical")
public class ItemController {

    private final ItemService itemService;

    @Operation(summary = "Listar todos los items", description = "Permite filtrar opcionalmente por tipo (Guitarra, Pedal, Amplificador, Cable)")
    @GetMapping
    public ResponseEntity<List<ItemResponseDTO>> listarItems(@RequestParam(required = false) String tipo) {
        return ResponseEntity.ok(itemService.listarItems(tipo));
    }

    @Operation(summary = "Obtener detalle de un item por ID")
    @GetMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> obtenerItem(@PathVariable Long id) {
        return itemService.obtenerItem(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear un nuevo item")
    @PostMapping
    public ResponseEntity<ItemResponseDTO> crearItem(@Valid @RequestBody ItemRequestDTO request) {
        return ResponseEntity.ok(itemService.crearItem(request));
    }

    @Operation(summary = "Actualizar un item existente")
    @PutMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> actualizarItem(
            @PathVariable Long id,
            @Valid @RequestBody ItemRequestDTO request) {
        return ResponseEntity.ok(itemService.actualizarItem(id, request));
    }

    @Operation(summary = "Eliminar un item completo y su carpeta Item_X en Drive")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarItem(@PathVariable Long id) throws IOException {
        itemService.eliminarItem(id);
        return ResponseEntity.noContent().build();
    }

    // --- Endpoints auxiliares para combos del Frontend ---
    @Operation(summary = "Listar marcas disponibles")
    @GetMapping("/marcas")
    public ResponseEntity<List<MarcaDTO>> listarMarcas() {
        return ResponseEntity.ok(itemService.listarMarcas());
    }

    @Operation(summary = "Crear una nueva marca")
    @PostMapping("/marcas")
    public ResponseEntity<MarcaDTO> crearMarca(@Valid @RequestBody MarcaDTO marcaDto) {
        return ResponseEntity.ok(itemService.crearMarca(marcaDto));
    }

    @Operation(summary = "Listar tipos de item")
    @GetMapping("/tipos")
    public ResponseEntity<List<TipoItemDTO>> listarTipos() {
        return ResponseEntity.ok(itemService.listarTipos());
    }
}