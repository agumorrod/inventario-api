package com.inventario.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.time.ZoneId;

@Entity
@Table(name = "amplificador", schema = "sch_inventario")
@Data
public class Amplificador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_amplificador")
    private Long idAmplificador;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String modelo;

    @Column(nullable = false)
    private Integer potencia;

    @Column(nullable = true)
    private Integer impedancia;

    @Column(nullable = false)
    private String altavoz;

    @Column(nullable = false)
    private Integer canales;

    @Column(nullable = false)
    private OffsetDateTime creado = OffsetDateTime.now(Clock.system(ZoneId.of("Europe/Madrid")) );

    @Column(nullable = false)
    private Boolean transistores = true;

    @Column(nullable = false)
    private Boolean valvulas = false;

    @Column(nullable = false)
    private Boolean footswitch = false;

    @Column(name = "loop_efectos", nullable = false)
    private Boolean loopEfectos = false;

    @Column(nullable = false)
    private Boolean reverb = false;

    private String comentarios;
}