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

import com.inventario.dto.PedalCreateDTO;
import com.inventario.dto.PedalResponseDTO;
import com.inventario.service.PedalService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pedales")
@RequiredArgsConstructor
@Tag(name = "Pedales", description = "CRUD específico de pedales de efectos")
public class PedalController {

    private final PedalService pedalService;

    @Operation(summary = "Listar todos los pedales")
    @GetMapping
    public ResponseEntity<List<PedalResponseDTO>> listar() {
        return ResponseEntity.ok(pedalService.listarTodos());
    }

    @Operation(summary = "Obtener pedal por ID")
    @GetMapping("/{id}")
    public ResponseEntity<PedalResponseDTO> obtener(@PathVariable Long id) {
        return pedalService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear nuevo pedal")
    @PostMapping
    public ResponseEntity<PedalResponseDTO> crear(@Valid @RequestBody PedalCreateDTO dto) {
        return ResponseEntity.ok(pedalService.crear(dto));
    }

    @Operation(summary = "Actualizar pedal existente")
    @PutMapping("/{id}")
    public ResponseEntity<PedalResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody PedalCreateDTO dto) {
        return ResponseEntity.ok(pedalService.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar pedal")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pedalService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}