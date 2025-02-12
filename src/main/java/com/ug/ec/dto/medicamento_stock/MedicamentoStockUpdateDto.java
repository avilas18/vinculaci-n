package com.ug.ec.dto.medicamento_stock;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class MedicamentoStockUpdateDto implements Serializable {
    private Long id;
    private String nombreMedicamento;
    private String presentacion;
    private String concentracion;
    private String laboratorioFabricante;
    private LocalDate fechaFabricacion;
    private LocalDate fechaCaducidad;
    private String lote;
    private String registroSanitario;
    private String informacionExtra;
    private String codigoBarra;
    private int stockInicial;
    private int stockActual;
    private String ubicacionAlmacen;
    private String observaciones;
    private LocalDate fechaUltimaReposicion;
    private LocalDate fechaProximaReposicion;
    private String reponsableIngreso;
    private Long medicamento;
}
