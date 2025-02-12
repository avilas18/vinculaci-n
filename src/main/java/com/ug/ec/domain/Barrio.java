package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "barrios")
public class Barrio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_barrio")
    private Long id;

    private String nombreBarrio;

    private Character estado;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "id_parroquia")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Parroquia parroquia;
}
