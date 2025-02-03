package com.ug.ec.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "detalle_catalogos")
public class DetalleCatalogo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_catalogo")
    private Long id;

    @Column(length = 250, nullable = false)
    private String descripcion;

    @Column(nullable = false)
    private char estado;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(nullable = false)
    private LocalDateTime fechaModificacion;

    @ManyToOne
    @JoinColumn(name = "id_catalogo", nullable = false)
    private Catalogo catalogo;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "detalles_catalogo_pacientes",
            joinColumns = @JoinColumn(name = "id_detalle_catalogo"),
            inverseJoinColumns = @JoinColumn(name = "id_paciente")
    )
    private Set<Paciente> pacientes = new HashSet<>();
}
