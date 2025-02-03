package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "contactos_paciente")
public class Contacto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contacto")
    private Long id;

    @Column(length = 80)
    private String parentezco;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_paciente")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Paciente paciente;

    @OneToOne
    @JoinColumn(name = "id_persona")
    private Persona persona;
}
