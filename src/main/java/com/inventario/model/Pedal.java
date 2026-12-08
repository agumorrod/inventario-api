package com.inventario.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.time.ZoneId;

@Entity
@Table(name = "pedal", schema = "sch_inventario")
@Data
public class Pedal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedal")
    private Long idPedal;

    @Column(nullable = false)
    private String modelo;

    @Column(name = "tipo_efecto", nullable = false)
    private String tipoEfecto;

    @Column(nullable = false)
    private Boolean mono;

    @Column(nullable = false)
    private Boolean estereo;

    @Column(name = "admite_pilas", nullable = false)
    private Boolean admitePilas;

    @Column(nullable = false)
    private OffsetDateTime creado = OffsetDateTime.now(Clock.system(ZoneId.of("Europe/Madrid")) );

    @Column(nullable = true)
    private String comentario;
}