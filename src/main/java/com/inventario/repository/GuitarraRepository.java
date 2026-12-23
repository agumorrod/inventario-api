package com.inventario.repository;

import com.inventario.model.Guitarra;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuitarraRepository extends JpaRepository<Guitarra, Long> {
    boolean existsByNumeroSerie(String numeroSerie);
}