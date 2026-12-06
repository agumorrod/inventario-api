package com.inventario.repository;
import com.inventario.model.TipoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoItemRepository extends JpaRepository<TipoItem, Long> {}