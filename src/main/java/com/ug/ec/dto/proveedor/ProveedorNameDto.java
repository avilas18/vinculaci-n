package com.ug.ec.dto.proveedor;

import lombok.Data;

import java.io.Serializable;

@Data
public class ProveedorNameDto implements Serializable {
    private String nombreProveedor;
    private String ruc;
}
