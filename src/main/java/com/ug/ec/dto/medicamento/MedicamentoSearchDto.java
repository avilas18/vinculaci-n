package com.ug.ec.dto.medicamento;

import com.ug.ec.dto.proveedor.ProveedorDto;
import com.ug.ec.dto.proveedor.ProveedorNameDto;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class MedicamentoSearchDto implements Serializable {
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private ProveedorNameDto proveedor;
}
