package com.ug.ec.pojos.medicamento;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.detallereceta.DetalleRecetaSimpleDTO;
import com.ug.ec.pojos.medicamentostock.MedicamentoStockSimpleDTO;
import com.ug.ec.pojos.proveedor.ProveedorSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Data
public class MedicamentoDTO implements Serializable {
    private Long id;

    private String nombre;

    private String descripcion;

    private BigDecimal precio;

    private ProveedorSimpleDTO proveedor;

    private Set<MedicamentoStockSimpleDTO> medicamentoStocks = new HashSet<>();

    @JsonIgnoreProperties({"medicamentos"})
    private Set<DetalleRecetaSimpleDTO> detalleRecetas = new HashSet<>();

}
