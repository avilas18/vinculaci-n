package com.ug.ec.pojos.medicamento_stock;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class MedicamentoStockUpdateDto implements Serializable {
    // Clase DTO para actualizar registros
    private  Long id;

    @NotNull(message = "es obligatorio")
    private String nombreMedicamento;

    @NotNull(message = "es obligatorio")
    private String presentacion;

    @NotNull(message = "es obligatorio")
    private String concentracion;

    @NotNull(message = "es obligatorio")
    private String laboratorioFabricante;

    @NotNull(message = "es obligatorio")
    private LocalDate fechaFabricacion;

    @NotNull(message = "es obligatorio")
    private LocalDate fechaCaducidad;

    @NotNull(message = "es obligatorio")
    private String lote;

    @NotNull(message = "es obligatorio")
    private String registroSanitario;

    @NotNull(message = "es obligatorio")
    private String informacionExtra;

    @NotNull(message = "es obligatorio")
    private String codigoBarra;

    @NotNull(message = "es obligatorio")
    private int stockInicial;

    @NotNull(message = "es obligatorio")
    private int stockActual;

    @NotNull(message = "es obligatorio")
    private String ubicacionAlmacen;

    private String observaciones;

    @NotNull(message = "es obligatorio")
    private LocalDate fechaUltimaReposicion;

    @NotNull(message = "es obligatorio")
    private LocalDate fechaProximaReposicion;

    @NotNull(message = "es obligatorio")
    private String reponsableIngreso;

    @NotNull(message = "es obligatorio")
    private Long medicamento;
}
