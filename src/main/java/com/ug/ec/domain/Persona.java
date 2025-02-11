package com.ug.ec.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "personas")
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_persona")
    private Long id;

    @Column(length = 80, nullable = false)
    private String primerApellido;

    @Column(length = 80, nullable = false)
    private String segundoApellido;

    @Column(length = 80, nullable = false)
    private String primerNombre;

    @Column(length = 80, nullable = false)
    private String segundoNombre;

    @Column(length = 10, unique = true, nullable = false)
    private String cedula;

    private Character estado;

    @Column(length = 10, unique = true, nullable = false)
    private String telefono;

    @Column(length = 80, nullable = false)
    private String direccion;

    @Column(length = 80)
    private String correoElectronico;
}
