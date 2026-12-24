package com.inventario.controller;

import com.inventario.dto.FotoResponseDTO;
import com.inventario.dto.FotoUpdateDTO;
import com.inventario.dto.GaleriaItemDTO;
import com.inventario.service.FotoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
@Tag(name = "Fotos", description = "CRUD de fotografías asociadas a los artículos en Google Drive")
public class FotoController {

    private final FotoService fotoService;

    @Operation(summary = "Listar todas las fotos de un item")
    @GetMapping("/{idItem}/fotos")
    public ResponseEntity<List<FotoResponseDTO>> listarFotosPorItem(@PathVariable Long idItem) {
        return ResponseEntity.ok(fotoService.listarFotosPorItem(idItem));
    }

    @Operation(summary = "Obtener metadatos de una foto por su ID")
    @GetMapping("/fotos/{idFoto}")
    public ResponseEntity<FotoResponseDTO> obtenerFoto(@PathVariable Long idFoto) {
        return ResponseEntity.ok(fotoService.obtenerFoto(idFoto));
    }

    // @Operation(summary = "Subir una nueva foto a la carpeta Item_X en Google
    // Drive")
    // @PostMapping(value = "/{idItem}/fotos", consumes =
    // MediaType.MULTIPART_FORM_DATA_VALUE)
    // public ResponseEntity<FotoResponseDTO> subirFoto(
    // @PathVariable Long idItem,
    // @RequestParam("archivo") MultipartFile archivo,
    // @RequestParam(value = "comentario", required = false) String comentario)
    // throws IOException {
    // return ResponseEntity.ok(fotoService.subirFoto(idItem, archivo, comentario));
    // }

    @Operation(summary = "Subir una o varias fotos a la carpeta Item_X en Google Drive")
    @PostMapping(value = "/{idItem}/fotos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<List<FotoResponseDTO>> subirFotos(
            @PathVariable Long idItem,
            @RequestParam("archivos") List<MultipartFile> archivos,
            @RequestParam(value = "comentario", required = false) String comentario) throws IOException {
        return ResponseEntity.ok(fotoService.subirVariasFotos(idItem, archivos, comentario));
    }

    @Operation(summary = "Actualizar nombre o comentario de una foto")
    @PutMapping("/fotos/{idFoto}")
    public ResponseEntity<FotoResponseDTO> actualizarFoto(
            @PathVariable Long idFoto,
            @Valid @RequestBody FotoUpdateDTO dto) {
        return ResponseEntity.ok(fotoService.actualizarFoto(idFoto, dto));
    }

    @Operation(summary = "Visualizar/descargar imagen binaria mediante proxy seguro")
    @GetMapping("/fotos/{idFoto}/imagen")
    public ResponseEntity<byte[]> verImagen(@PathVariable Long idFoto) throws IOException {
        byte[] imagenBytes = fotoService.descargarImagenBytes(idFoto);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imagenBytes);
    }

    @Operation(summary = "Eliminar una foto de Google Drive y de la base de datos")
    @DeleteMapping("/fotos/{idFoto}")
    public ResponseEntity<Void> eliminarFoto(@PathVariable Long idFoto) throws IOException {
        fotoService.eliminarFoto(idFoto);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Marcar una foto como favorita (foto principal del item)")
    @PatchMapping("/fotos/{idFoto}/favorita")
    public ResponseEntity<FotoResponseDTO> marcarFavorita(@PathVariable Long idFoto) {
        return ResponseEntity.ok(fotoService.marcarComoFavorita(idFoto));
    }

    @Operation(summary = "Obtener galería de fotos agrupada por tipo de item (Guitarra, Amplificador, Pedal, Cable)")
    @GetMapping("/galeria")
    public ResponseEntity<List<GaleriaItemDTO>> obtenerGaleria(@RequestParam(required = false) String tipo) {
        return ResponseEntity.ok(fotoService.obtenerGaleriaPorTipo(tipo));
    }

}