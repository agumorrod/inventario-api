package com.inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inventario.dto.PedalCreateDTO;
import com.inventario.dto.PedalResponseDTO;
import com.inventario.mapper.ItemMapper;
import com.inventario.model.Pedal;
import com.inventario.repository.ItemRepository;
import com.inventario.repository.PedalRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedalService {

    private final PedalRepository pedalRepository;
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Transactional(readOnly = true)
    public List<PedalResponseDTO> listarTodos() {
        return pedalRepository.findAll().stream()
                .map(itemMapper::toPedalResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<PedalResponseDTO> obtenerPorId(Long id) {
        return pedalRepository.findById(id)
                .map(itemMapper::toPedalResponseDTO);
    }

    @Transactional
    public PedalResponseDTO crear(PedalCreateDTO dto) {
        Pedal entidad = itemMapper.toPedalEntity(dto);
        return itemMapper.toPedalResponseDTO(pedalRepository.save(entidad));
    }

    @Transactional
    public PedalResponseDTO actualizar(Long id, PedalCreateDTO dto) {
        Pedal entidad = pedalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedal no encontrado con ID: " + id));

        itemMapper.updatePedalFromDto(dto, entidad);
        return itemMapper.toPedalResponseDTO(pedalRepository.save(entidad));
    }

    @Transactional
    public void eliminar(Long id) {
        Pedal entidad = pedalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedal no encontrado con ID: " + id));

        itemRepository.findByPedalIdPedal(id).ifPresent(item -> {
            item.setPedal(null);
            itemRepository.save(item);
        });

        pedalRepository.delete(entidad);
    }
}