package com.inventario.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Clock;
import java.time.OffsetDateTime;

@Entity
@Table(name = "marca", schema = "sch_inventario")
@Data
public class Marca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_marca")
    private Long idMarca;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Column(nullable = false)
    private OffsetDateTime creado = Clock.systemDefaultZone().instant().atOffset(java.time.ZoneId.systemDefault().getRules().getOffset(java.time.Instant.now()));

    @Column(nullable = true)
    private String comentario;
}