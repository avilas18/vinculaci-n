package com.ug.ec.pojos.contacto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class ContactoCreateDto implements Serializable {
    @NotNull(message = "es obligatorio")
    private String parentezco;

    @NotNull(message = "es obligatorio")
    private Long paciente;

    @NotNull(message = "es obligatorio")
    private Long persona;
}
