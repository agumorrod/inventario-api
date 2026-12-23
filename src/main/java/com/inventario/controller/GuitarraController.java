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

import com.inventario.dto.GuitarraCreateDTO;
import com.inventario.dto.GuitarraResponseDTO;
import com.inventario.service.GuitarraService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/guitarras")
@RequiredArgsConstructor
@Tag(name = "Guitarras", description = "CRUD específico de guitarras")
public class GuitarraController {

    private final GuitarraService guitarraService;

    @Operation(summary = "Listar todas las guitarras")
    @GetMapping
    public ResponseEntity<List<GuitarraResponseDTO>> listar() {
        return ResponseEntity.ok(guitarraService.listarTodas());
    }

    @Operation(summary = "Obtener guitarra por ID")
    @GetMapping("/{id}")
    public ResponseEntity<GuitarraResponseDTO> obtener(@PathVariable Long id) {
        return guitarraService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear nueva guitarra")
    @PostMapping
    public ResponseEntity<GuitarraResponseDTO> crear(@Valid @RequestBody GuitarraCreateDTO dto) {
        return ResponseEntity.ok(guitarraService.crear(dto));
    }

    @Operation(summary = "Actualizar guitarra existente")
    @PutMapping("/{id}")
    public ResponseEntity<GuitarraResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody GuitarraCreateDTO dto) {
        return ResponseEntity.ok(guitarraService.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar guitarra")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        guitarraService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}