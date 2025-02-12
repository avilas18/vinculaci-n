package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "parroquias")
public class Parroquia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parroquia")
    private Long id;

    @Column(length = 100)
    private String nombreParroquia;

    private Character estado;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_canton")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Canton canton;
}
