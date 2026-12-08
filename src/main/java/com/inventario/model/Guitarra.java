package com.inventario.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.time.ZoneId;

@Entity
@Table(name = "guitarra", schema = "sch_inventario")
@Data
public class Guitarra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_guitarra")
    private Long idGuitarra;

    @Column(name = "numero_serie", unique = true)
    private String numeroSerie;

    @Column(name = "modelo", nullable = true)
    private String modelo;

    @Column(name = "radio_mastil")
    private Double radioMastil;

    @Column(name = "madera_mastil")
    private String maderaMastil;

    @Column(name = "madera_cuerpo")
    private String maderaCuerpo;

    @Column(name = "pastillas", nullable = true)
    private String pastillas;

    @Column(name = "pastillas_configuracion")
    private String pastillasConfiguracion;

    @Column(name = "pastillas_comentarios")
    private String pastillasComentarios;

    @Column(name = "afinadores_bloqueo")
    private Boolean afinadoresBloqueo;

    @Column(nullable = false)
    private OffsetDateTime creado = OffsetDateTime.now(Clock.system(ZoneId.of("Europe/Madrid")) );

    @Column(name = "comentarios", nullable = true)
    private String comentarios;
}