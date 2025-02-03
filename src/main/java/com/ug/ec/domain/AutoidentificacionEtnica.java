package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "autoidentificaciones_etnicas")
public class AutoidentificacionEtnica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_autoidentificacion_etnica")
    private Long id;

    @Column(length = 100)
    private String nombreAutoidentificacionEtnica;

    private char estado;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_paciente")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Paciente paciente;
}
