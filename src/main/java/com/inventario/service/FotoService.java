package com.inventario.service;

import com.inventario.dto.FotoResponseDTO;
import com.inventario.dto.FotoUpdateDTO;
import com.inventario.mapper.ItemMapper;
import com.inventario.model.Foto;
import com.inventario.model.Item;
import com.inventario.repository.FotoRepository;
import com.inventario.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FotoService {

    private final FotoRepository fotoRepository;
    private final ItemRepository itemRepository;
    private final GoogleDriveService driveService;
    private final ItemMapper itemMapper;

    @Transactional(readOnly = true)
    public List<FotoResponseDTO> listarFotosPorItem(Long idItem) {
        if (!itemRepository.existsById(idItem)) {
            throw new RuntimeException("Item no encontrado con ID: " + idItem);
        }
        return fotoRepository.findByItemIdItem(idItem).stream()
                .map(itemMapper::toFotoResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public FotoResponseDTO obtenerFoto(Long idFoto) {
        Foto foto = fotoRepository.findById(idFoto)
                .orElseThrow(() -> new RuntimeException("Foto no encontrada con ID: " + idFoto));
        return itemMapper.toFotoResponseDTO(foto);
    }

    @Transactional
    public FotoResponseDTO subirFoto(Long idItem, MultipartFile archivo, String comentario) throws IOException {
        Item item = itemRepository.findById(idItem)
                .orElseThrow(() -> new RuntimeException("Item no encontrado con ID: " + idItem));

        String driveFileId = driveService.uploadFile(archivo, idItem);

        Foto foto = new Foto();
        foto.setUrl(driveFileId);
        foto.setNombre(archivo.getOriginalFilename() != null ? archivo.getOriginalFilename() : "foto.jpg");
        foto.setComentario(comentario);
        foto.setItem(item);

        Foto guardada = fotoRepository.save(foto);
        return itemMapper.toFotoResponseDTO(guardada);
    }

    @Transactional
    public FotoResponseDTO actualizarFoto(Long idFoto, FotoUpdateDTO dto) {
        Foto foto = fotoRepository.findById(idFoto)
                .orElseThrow(() -> new RuntimeException("Foto no encontrada con ID: " + idFoto));

        if (dto.nombre() != null && !dto.nombre().isBlank()) {
            foto.setNombre(dto.nombre());
        }
        if (dto.comentario() != null) {
            foto.setComentario(dto.comentario());
        }

        Foto actualizada = fotoRepository.save(foto);
        return itemMapper.toFotoResponseDTO(actualizada);
    }

    @Transactional(readOnly = true)
    public byte[] descargarImagenBytes(Long idFoto) throws IOException {
        Foto foto = fotoRepository.findById(idFoto)
                .orElseThrow(() -> new RuntimeException("Foto no encontrada con ID: " + idFoto));
        return driveService.downloadFile(foto.getUrl());
    }

    @Transactional
    public void eliminarFoto(Long idFoto) throws IOException {
        Foto foto = fotoRepository.findById(idFoto)
                .orElseThrow(() -> new RuntimeException("Foto no encontrada con ID: " + idFoto));

        if (foto.getUrl() != null) {
            driveService.deleteFile(foto.getUrl());
        }

        Item item = foto.getItem();
        if (item != null) {
            item.getFotos().remove(foto);
            itemRepository.save(item);
        } else {
            fotoRepository.delete(foto);
        }
    }
}