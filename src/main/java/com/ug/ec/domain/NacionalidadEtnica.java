package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "nacionalidades_etnicas")
public class NacionalidadEtnica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_nacionalidad_etnica")
    private Long id;

    private String nombreNacionalidadEtnica;

    private Character estado;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "id_pueblo")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Pueblo pueblo;
}
