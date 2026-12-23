package com.inventario.repository;

import com.inventario.model.Cable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CableRepository extends JpaRepository<Cable, Long> {}