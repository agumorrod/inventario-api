package com.inventario.repository;

import com.inventario.model.Pedal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedalRepository extends JpaRepository<Pedal, Long> {
}