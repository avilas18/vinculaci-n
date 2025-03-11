package com.ug.ec.pojos.medicamento;

import com.ug.ec.pojos.proveedor.ProveedorSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class MedicamentoSimpleDTO implements Serializable {
    private Long id;

    private String nombre;

    private String descripcion;

    private BigDecimal precio;

    private ProveedorSimpleDTO proveedor;
}
