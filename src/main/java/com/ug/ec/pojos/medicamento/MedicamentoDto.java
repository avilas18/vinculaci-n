package com.ug.ec.pojos.medicamento;

import com.ug.ec.pojos.proveedor.ProveedorDto;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class MedicamentoDto implements Serializable {
    // Clase DTO para consultas con permisos ADMIN y para el metodo CREATE
    private Long id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private ProveedorDto proveedor;
}
