package com.ug.ec.pojos.proveedor;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.medicamento.MedicamentoSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class ProveedorDTO implements Serializable {
    private Long id;

    private String nombreProveedor;

    private String ruc;

    private String direccion;

    private String celular;

    private String ciudad;

    private String correo;

    private String telefonoVendedor;

    private String condicionesEntrega;

    @JsonIgnoreProperties({"proveedor"})
    private Set<MedicamentoSimpleDTO> medicamentos = new HashSet<>();

}
