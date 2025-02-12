package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

@Data
@Entity
@Table(name = "medicamentos_stock")
public class MedicamentoStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_medicamento_stock")
    private long id;

    @Column(length = 250, nullable = false)
    private String nombreMedicamento;

    @Column(length = 250, nullable = false)
    private String presentacion;

    @Column(length = 50, nullable = false)
    private String concentracion;

    @Column(length = 250, nullable = false)
    private String laboratorioFabricante;

    private LocalDate fechaFabricacion;

    private LocalDate fechaCaducidad;

    @Column(length = 250, nullable = false)
    private String lote;

    @Column(length = 250, nullable = false)
    private String registroSanitario;

    @Column(length = 250)
    private String informacionExtra;

    @Column(length = 50)
    private String codigoBarra;

    private int stockInicial;

    private int stockActual;

    @Column(length = 250, nullable = false)
    private String ubicacionAlmacen;

    @Column(length = 250)
    private String observaciones;

    private LocalDate fechaUltimaReposicion;

    private LocalDate fechaProximaReposicion;

    @Column(length = 250, nullable = false)
    private String reponsableIngreso;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_medicamento")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Medicamento medicamento;

}
