package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "detalle_recetas")
public class DetalleReceta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_receta")
    private Long id;

    @Column(length = 80)
    private String nombreMedicamento;

    @Column(length = 80)
    private String dosis;

    @Column(length = 50)
    private String frecuencia;

    @Column(length = 50)
    private String duracion;

    @Column(length = 50)
    private String instrucciones;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_receta")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Receta receta;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "detalle_receta_medicamentos",
            joinColumns = @JoinColumn(name = "id_detalle_receta"),
            inverseJoinColumns = @JoinColumn(name = "id_medicamento")
    )
    private Set<Medicamento> medicamentos = new HashSet<>();

}
