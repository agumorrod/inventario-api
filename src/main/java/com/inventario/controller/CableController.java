package com.inventario.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventario.dto.CableCreateDTO;
import com.inventario.dto.CableResponseDTO;
import com.inventario.service.CableService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cables")
@RequiredArgsConstructor
@Tag(name = "Cables", description = "CRUD específico de cables y conexiones")
public class CableController {

    private final CableService cableService;

    @Operation(summary = "Listar todos los cables")
    @GetMapping
    public ResponseEntity<List<CableResponseDTO>> listar() {
        return ResponseEntity.ok(cableService.listarTodos());
    }

    @Operation(summary = "Obtener cable por ID")
    @GetMapping("/{id}")
    public ResponseEntity<CableResponseDTO> obtener(@PathVariable Long id) {
        return cableService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear nuevo cable")
    @PostMapping
    public ResponseEntity<CableResponseDTO> crear(@Valid @RequestBody CableCreateDTO dto) {
        return ResponseEntity.ok(cableService.crear(dto));
    }

    @Operation(summary = "Actualizar cable existente")
    @PutMapping("/{id}")
    public ResponseEntity<CableResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody CableCreateDTO dto) {
        return ResponseEntity.ok(cableService.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar cable")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cableService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}