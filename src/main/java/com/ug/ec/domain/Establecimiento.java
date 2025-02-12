package com.ug.ec.domain;

import jakarta.persistence.*;

import lombok.Data;
import org.hibernate.Length;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "establecimientos")
public class Establecimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_establecimiento")
    private long id;

    @Column(length = 120, nullable = false)
    private String institucionSistema;

    @Column(length = 120, nullable = false)
    private String establecimientoSalud;

    private int unicodigo;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(nullable = false)
    private Character estado;

    @OneToMany(mappedBy = "establecimiento", cascade = CascadeType.ALL)
    Set<Usuario> usuarios = new HashSet<>();

}
