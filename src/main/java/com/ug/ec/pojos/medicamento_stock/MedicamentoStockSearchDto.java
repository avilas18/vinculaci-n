package com.ug.ec.pojos.medicamento_stock;

import com.ug.ec.pojos.medicamento.MedicamentoNameDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class MedicamentoStockSearchDto implements Serializable {
    // Clase DTO para búsqueda de Medicamento_Stock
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
    private MedicamentoNameDto medicamento;
}
