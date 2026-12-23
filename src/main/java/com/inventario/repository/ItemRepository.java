package com.inventario.repository;

import com.inventario.model.Item;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ItemRepository extends JpaRepository<Item, Long> {
    @Override
    @EntityGraph(attributePaths = { "fotos", "marca", "guitarra", "amplificador", "pedal", "cable" })
    List<Item> findAll();

    @EntityGraph(attributePaths = { "fotos", "marca", "guitarra", "amplificador", "pedal", "cable" })
    List<Item> findByTipo(String tipo);

    @Override
    @EntityGraph(attributePaths = { "fotos", "marca", "guitarra", "amplificador", "pedal", "cable" })
    Optional<Item> findById(Long id);

    Optional<Item> findByGuitarraIdGuitarra(Long idGuitarra);

    Optional<Item> findByAmplificadorIdAmplificador(Long idAmplificador);

    Optional<Item> findByPedalIdPedal(Long idPedal);

    Optional<Item> findByCableIdCable(Long idCable);

}