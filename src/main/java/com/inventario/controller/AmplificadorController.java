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

import com.inventario.dto.AmplificadorCreateDTO;
import com.inventario.dto.AmplificadorResponseDTO;
import com.inventario.service.AmplificadorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/amplificadores")
@RequiredArgsConstructor
@Tag(name = "Amplificadores", description = "CRUD específico de amplificadores")
public class AmplificadorController {

    private final AmplificadorService amplificadorService;

    @Operation(summary = "Listar todos los amplificadores")
    @GetMapping
    public ResponseEntity<List<AmplificadorResponseDTO>> listar() {
        return ResponseEntity.ok(amplificadorService.listarTodos());
    }

    @Operation(summary = "Obtener amplificador por ID")
    @GetMapping("/{id}")
    public ResponseEntity<AmplificadorResponseDTO> obtener(@PathVariable Long id) {
        return amplificadorService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear nuevo amplificador")
    @PostMapping
    public ResponseEntity<AmplificadorResponseDTO> crear(@Valid @RequestBody AmplificadorCreateDTO dto) {
        return ResponseEntity.ok(amplificadorService.crear(dto));
    }

    @Operation(summary = "Actualizar amplificador existente")
    @PutMapping("/{id}")
    public ResponseEntity<AmplificadorResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody AmplificadorCreateDTO dto) {
        return ResponseEntity.ok(amplificadorService.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar amplificador")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        amplificadorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}