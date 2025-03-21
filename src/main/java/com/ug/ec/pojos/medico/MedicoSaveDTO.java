package com.ug.ec.pojos.medico;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.sql.Blob;

@Data
public class MedicoSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String especialidad;

    @JsonIgnore // Evita que Jackson intente serializar Blob
    private Blob firma;

    @JsonIgnore // Evita problemas de serialización
    private Blob sello;

    @NotNull(message = "es obligatorio")
    private Long persona;

    @NotNull(message = "es obligatorio")
    private Long usuario;

}
