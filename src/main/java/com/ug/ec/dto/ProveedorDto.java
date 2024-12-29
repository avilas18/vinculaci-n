package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ProveedorDto implements Serializable {
    private Long id;
    private String nombreProveedor;
    private String ruc;
    private String direccion;
    private String celular;
    private String ciudad;
    private String correo;
    private String telefonoVendedor;
    private String condicionesEntrega;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
}
