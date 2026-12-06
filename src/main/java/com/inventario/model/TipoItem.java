package com.inventario.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Entity
@Table(name = "tipo_item", schema = "sch_inventario")
@Data
public class TipoItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_item")
    private Long idTipoItem;

    @Column(unique = true)
    private String nombre;

    private OffsetDateTime creado = OffsetDateTime.now();
}