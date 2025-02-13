package com.ug.ec.pojos.medicamento_stock;

import com.ug.ec.pojos.medicamento.MedicamentoDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class MedicamentoStockDto implements Serializable {
    // Clase DTO para consultas con permisos ADMIN y para el metodo CREATE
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
    private MedicamentoDto medicamento;
}
