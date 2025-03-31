package com.ug.ec.pojos.medico;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Data;

import java.io.Serializable;
import java.sql.Blob;

@Data
public class MedicoSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String especialidad;

    @NotNull(message = "es obligatorio")
    private Long persona;

    @NotNull(message = "es obligatorio")
    private Long usuario;

}
