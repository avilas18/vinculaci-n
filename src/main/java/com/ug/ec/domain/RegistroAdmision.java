package com.ug.ec.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "registros_admision")
public class RegistroAdmision {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro_admision")
    private Long id;

    private LocalDateTime fechaAdmision;

    @Column(length = 80)
    private String observacion;

    // TODO - RELACION ESTABLECIMIENTO, USUARIO
}
