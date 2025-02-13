package com.ug.ec.pojos.medicamento;

import com.ug.ec.pojos.proveedor.ProveedorNameDto;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class MedicamentoSearchDto implements Serializable {
    // Clase DTO para búsqueda de Medicamento
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private ProveedorNameDto proveedor;
}
