package com.inventario.controller;

import com.inventario.model.*;
import com.inventario.repository.*;
import com.inventario.service.GoogleDriveService;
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
public class ItemController {

    private final ItemRepository itemRepository;
    private final FotoRepository fotoRepository;
    private final MarcaRepository marcaRepository;
    private final TipoItemRepository tipoItemRepository;
    private final GoogleDriveService driveService;

    // 1. Listar todos los items (o filtrar por ?tipo=Guitarra)
    @GetMapping
    public List<Item> listarItems(@RequestParam(required = false) String tipo) {
        if (tipo != null && !tipo.isBlank()) {
            return itemRepository.findByTipo(tipo);
        }
        return itemRepository.findAll();
    }

    // 2. Obtener un item por ID
    @GetMapping("/{id}")
    public ResponseEntity<Item> obtenerItem(@PathVariable Long id) {
        return itemRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Crear un nuevo item (enviando el JSON con
    // guitarra/pedal/cable/amplificador anidado)
    @PostMapping
    public ResponseEntity<Item> crearItem(@RequestBody Item item) {
        return ResponseEntity.ok(itemRepository.save(item));
    }

    // 4. Subir una foto a Google Drive dentro de la carpeta Item_X y asociarla al
    // Item
    @PostMapping(value = "/{idItem}/fotos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Foto> subirFoto(
            @PathVariable Long idItem,
            @RequestParam("archivo") MultipartFile archivo,
            @RequestParam(value = "comentario", required = false) String comentario) throws IOException {

        Item item = itemRepository.findById(idItem)
                .orElseThrow(() -> new RuntimeException("Item no encontrado"));

        String driveFileId = driveService.uploadFile(archivo, idItem);

        Foto foto = new Foto();
        foto.setUrl(driveFileId);
        foto.setNombre(archivo.getOriginalFilename() != null ? archivo.getOriginalFilename() : "foto.jpg");
        foto.setComentario(comentario);
        foto.setItem(item);

        return ResponseEntity.ok(fotoRepository.save(foto));
    }

    // 5. Descargar/ver una foto privada desde Google Drive mediante proxy
    @GetMapping("/fotos/{idFoto}/imagen")
    public ResponseEntity<byte[]> verFoto(@PathVariable Long idFoto) throws IOException {
        Foto foto = fotoRepository.findById(idFoto)
                .orElseThrow(() -> new RuntimeException("Foto no encontrada"));

        byte[] imagenBytes = driveService.downloadFile(foto.getUrl());

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imagenBytes);
    }

    // 5.1. Eliminar una foto suelta (de Google Drive y de la base de datos)
    @DeleteMapping("/fotos/{idFoto}")
    public ResponseEntity<Void> eliminarFoto(@PathVariable Long idFoto) throws IOException {
        Foto foto = fotoRepository.findById(idFoto)
                .orElseThrow(() -> new RuntimeException("Foto no encontrada"));

        // 1. Borrar el archivo en Google Drive
        if (foto.getUrl() != null) {
            driveService.deleteFile(foto.getUrl());
        }

        // 2. Quitar la foto de la lista del Item (orphanRemoval = true se encarga del
        // DELETE en PostgreSQL)
        Item item = foto.getItem();
        if (item != null) {
            item.getFotos().remove(foto);
            itemRepository.save(item);
        } else {
            fotoRepository.delete(foto);
        }

        return ResponseEntity.noContent().build();
    }

    // 6. Eliminar un item (borra su carpeta Item_X completa en Google Drive)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarItem(@PathVariable Long id) throws IOException {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado"));

        // Elimina la carpeta Item_X junto con todas sus fotos en Drive
        driveService.deleteItemFolder(id);

        itemRepository.delete(item);
        return ResponseEntity.noContent().build();
    }

    // --- Endpoints auxiliares para combos del Frontend ---
    @GetMapping("/marcas")
    public List<Marca> listarMarcas() {
        return marcaRepository.findAll();
    }

    @PostMapping("/marcas")
    public Marca crearMarca(@RequestBody Marca marca) {
        return marcaRepository.save(marca);
    }

    @GetMapping("/tipos")
    public List<TipoItem> listarTipos() {
        return tipoItemRepository.findAll();
    }
}