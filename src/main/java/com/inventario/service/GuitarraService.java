package com.inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inventario.dto.GuitarraCreateDTO;
import com.inventario.dto.GuitarraResponseDTO;
import com.inventario.mapper.ItemMapper;
import com.inventario.model.Guitarra;
import com.inventario.repository.GuitarraRepository;
import com.inventario.repository.ItemRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuitarraService {

    private final GuitarraRepository guitarraRepository;
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Transactional(readOnly = true)
    public List<GuitarraResponseDTO> listarTodas() {
        return guitarraRepository.findAll().stream()
                .map(itemMapper::toGuitarraResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<GuitarraResponseDTO> obtenerPorId(Long id) {
        return guitarraRepository.findById(id)
                .map(itemMapper::toGuitarraResponseDTO);
    }

    @Transactional
    public GuitarraResponseDTO crear(GuitarraCreateDTO dto) {
        if (dto.numeroSerie() != null && !dto.numeroSerie().isBlank()
                && guitarraRepository.existsByNumeroSerie(dto.numeroSerie())) {
            throw new IllegalArgumentException("Ya existe una guitarra con el número de serie: " + dto.numeroSerie());
        }
        Guitarra entidad = itemMapper.toGuitarraEntity(dto);
        return itemMapper.toGuitarraResponseDTO(guitarraRepository.save(entidad));
    }

    @Transactional
    public GuitarraResponseDTO actualizar(Long id, GuitarraCreateDTO dto) {
        Guitarra entidad = guitarraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guitarra no encontrada con ID: " + id));

        itemMapper.updateGuitarraFromDto(dto, entidad);
        return itemMapper.toGuitarraResponseDTO(guitarraRepository.save(entidad));
    }

    @Transactional
    public void eliminar(Long id) {
        Guitarra entidad = guitarraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guitarra no encontrada con ID: " + id));

        itemRepository.findByGuitarraIdGuitarra(id).ifPresent(item -> {
            item.setGuitarra(null);
            itemRepository.save(item);
        });

        guitarraRepository.delete(entidad);
    }
}