package com.ug.ec.pojos.proveedor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

@Data
public class ProveedorSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    @Size(max = 120)
    private String nombreProveedor;

    @NotNull(message = "es obligatorio")
    @Size(max = 13, message = "debe contener un máximo de 13 dígitos")
    private String ruc;

    @NotNull(message = "es obligatorio")
    @Size(max = 120)
    private String direccion;

    @NotNull(message = "es obligatorio")
    @Size(max = 10, message = "debe contener un máximo de 10 dígitos")
    private String celular;

    @NotNull(message = "es obligatorio")
    @Size(max = 50)
    private String ciudad;

    @NotNull(message = "es obligatorio")
    @Size(max = 120)
    @Email(message = "debe ser válido")
    private String correo;

    @NotNull(message = "es obligatorio")
    @Size(max = 10, message = "debe contener un máximo de 10 dígitos")
    private String telefonoVendedor;

    @NotNull(message = "es obligatorio")
    @Size(max = 250)
    private String condicionesEntrega;

}
