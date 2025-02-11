package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "cantones")
public class Canton {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_canton")
    private Long id;

    @Column(length = 100)
    private String nombreCanton;

    private Character estado;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_provincia")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Provincia provincia;
}
