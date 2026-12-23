package com.inventario.repository;
import com.inventario.model.Foto;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FotoRepository extends JpaRepository<Foto, Long> {
    List<Foto> findByItemIdItem(Long idItem);
}