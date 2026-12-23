package com.inventario.model;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.time.ZoneId;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "fotos", schema = "sch_inventario")
@Data
public class Foto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_foto")
    private Long idFoto;

    // Almacena el ID del archivo en Google Drive
    @Column(nullable = false)
    private String url;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = true)
    private String comentario;

    @Column(nullable = false)
    private OffsetDateTime creado = OffsetDateTime.now(Clock.system(ZoneId.of("Europe/Madrid")));

    @Column(nullable = false)
    private Boolean favorita = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_item", nullable = false)
    @JsonIgnore
    private Item item;
}