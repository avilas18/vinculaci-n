package com.ug.ec.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "provincias")
public class Provincia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_provincia")
    private Long id;

    @Column(length = 100)
    private String nombreProvincia;

    private Character estado;
}
