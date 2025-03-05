package com.ug.ec.pojos.persona;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

@Data
public class PersonaSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    @Size(max = 80)
    private String primerApellido;

    @NotNull(message = "es obligatorio")
    @Size(max = 80)
    private String segundoApellido;

    @NotNull(message = "es obligatorio")
    @Size(max = 80)
    private String primerNombre;

    @NotNull(message = "es obligatorio")
    @Size(max = 80)
    private String segundoNombre;

    @NotNull(message = "es obligatorio")
    @Size(min = 10, max = 10, message = "debe contener 10 dígitos")
    private String cedula;

    @NotNull(message = "es obligatorio")
    private Character estado;

    @NotNull(message = "es obligatorio")
    @Size(max = 10, message = "debe contener un máximo de 10 dígitos")
    private String telefono;

    @NotNull(message = "es obligatorio")
    @Size(max = 80)
    private String direccion;

    @Email(message = "debe ser válido")
    @Size(max = 80)
    private String correoElectronico;
}
