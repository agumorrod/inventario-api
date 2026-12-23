package com.inventario.repository;

import com.inventario.model.Foto;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FotoRepository extends JpaRepository<Foto, Long> {
    List<Foto> findByItemIdItem(Long idItem);

    List<Foto> findByItemIdItemOrderByFavoritaDescIdFotoAsc(Long idItem);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Foto f SET f.favorita = false WHERE f.item.idItem = :idItem")
    void desmarcarFavoritasPorItem(@Param("idItem") Long idItem);

}