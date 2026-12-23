package com.inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inventario.dto.AmplificadorCreateDTO;
import com.inventario.dto.AmplificadorResponseDTO;
import com.inventario.mapper.ItemMapper;
import com.inventario.model.Amplificador;
import com.inventario.repository.AmplificadorRepository;
import com.inventario.repository.ItemRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AmplificadorService {

    private final AmplificadorRepository amplificadorRepository;
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Transactional(readOnly = true)
    public List<AmplificadorResponseDTO> listarTodos() {
        return amplificadorRepository.findAll().stream()
                .map(itemMapper::toAmplificadorResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<AmplificadorResponseDTO> obtenerPorId(Long id) {
        return amplificadorRepository.findById(id)
                .map(itemMapper::toAmplificadorResponseDTO);
    }

    @Transactional
    public AmplificadorResponseDTO crear(AmplificadorCreateDTO dto) {
        Amplificador entidad = itemMapper.toAmplificadorEntity(dto);
        return itemMapper.toAmplificadorResponseDTO(amplificadorRepository.save(entidad));
    }

    @Transactional
    public AmplificadorResponseDTO actualizar(Long id, AmplificadorCreateDTO dto) {
        Amplificador entidad = amplificadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Amplificador no encontrado con ID: " + id));

        itemMapper.updateAmplificadorFromDto(dto, entidad);
        return itemMapper.toAmplificadorResponseDTO(amplificadorRepository.save(entidad));
    }

    @Transactional
    public void eliminar(Long id) {
        Amplificador entidad = amplificadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Amplificador no encontrado con ID: " + id));

        itemRepository.findByAmplificadorIdAmplificador(id).ifPresent(item -> {
            item.setAmplificador(null);
            itemRepository.save(item);
        });

        amplificadorRepository.delete(entidad);
    }
}