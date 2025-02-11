package com.ug.ec.dto.contacto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class ContactoUpdateDto implements Serializable {
    private Long id;
    @NotNull(message = "es obligatorio")
    private String parentezco;

    @NotNull(message = "es obligatorio")
    private Long paciente;

    @NotNull(message = "es obligatorio")
    private Long persona;
}
