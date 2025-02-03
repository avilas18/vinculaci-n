package com.ug.ec.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MedicamentoStockDto {
    private Long id;
    private String nombre;
    private String presentacion;
    private String concentracion;
    private String laboratorioFabricante;
    private LocalDate fechaFabricacion;
    private LocalDate fechaCaducidad;
    private String lote;
    private String registroSanitario;
    private String informacionExtra;
    private String codigoBarras;
    private int stokInicial;
    private int stokActual;
    private String ubicacionAlamacen;
    private String observaciones;
    private LocalDate fechaUltimaObservacion;
    private LocalDate fechaProximaObservacion;
    private String responsableIngreso;
    private Long idMedicamento;
}
