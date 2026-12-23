package com.inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inventario.dto.CableCreateDTO;
import com.inventario.dto.CableResponseDTO;
import com.inventario.mapper.ItemMapper;
import com.inventario.model.Cable;
import com.inventario.repository.CableRepository;
import com.inventario.repository.ItemRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CableService {

    private final CableRepository cableRepository;
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Transactional(readOnly = true)
    public List<CableResponseDTO> listarTodos() {
        return cableRepository.findAll().stream()
                .map(itemMapper::toCableResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<CableResponseDTO> obtenerPorId(Long id) {
        return cableRepository.findById(id)
                .map(itemMapper::toCableResponseDTO);
    }

    @Transactional
    public CableResponseDTO crear(CableCreateDTO dto) {
        Cable entidad = itemMapper.toCableEntity(dto);
        return itemMapper.toCableResponseDTO(cableRepository.save(entidad));
    }

    @Transactional
    public CableResponseDTO actualizar(Long id, CableCreateDTO dto) {
        Cable entidad = cableRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cable no encontrado con ID: " + id));

        itemMapper.updateCableFromDto(dto, entidad);
        return itemMapper.toCableResponseDTO(cableRepository.save(entidad));
    }

    @Transactional
    public void eliminar(Long id) {
        Cable entidad = cableRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cable no encontrado con ID: " + id));

        itemRepository.findByCableIdCable(id).ifPresent(item -> {
            item.setCable(null);
            itemRepository.save(item);
        });

        cableRepository.delete(entidad);
    }
}