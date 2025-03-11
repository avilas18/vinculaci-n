package com.ug.ec.pojos.proveedor;

import lombok.Data;

import java.io.Serializable;

@Data
public class ProveedorSimpleDTO implements Serializable {
    private Long id;

    private String nombreProveedor;

    private String ruc;

    private String direccion;

    private String celular;

    private String ciudad;

    private String correo;

    private String telefonoVendedor;

    private String condicionesEntrega;
}
