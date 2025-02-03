package com.ug.ec.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "empleados")
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empleado")
    private Long id;

    @OneToOne
    @JoinColumn(name = "id_user")
    private Usuario usuario;

    @OneToOne
    @JoinColumn(name = "id_persona")
    private Persona persona;
}
