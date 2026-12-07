package com.inventario.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.time.ZoneId;

@Entity
@Table(name = "cable", schema = "sch_inventario")
@Data
public class Cable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cable")
    private Long idCable;

    @Column(name = "longitud_cm")
    private Integer longitudCm;

    @Column(name = "longitud_m")
    private Integer longitudM;

    @Column(nullable = false)
    private OffsetDateTime creado = OffsetDateTime.now(Clock.system(ZoneId.of("Europe/Madrid")) );

    @Column(nullable = false)
    private Boolean mono = false;

    @Column(nullable = false)
    private Boolean estereo = false;

    @Column(nullable = false)
    private Boolean trs = false;

    @Column(nullable = false)
    private Boolean usb = false;

    @Column(name = "usb_c", nullable = false)
    private Boolean usbC = false;

    private String comentario;
}