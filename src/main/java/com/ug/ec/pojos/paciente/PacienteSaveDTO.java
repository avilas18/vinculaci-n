package com.ug.ec.pojos.paciente;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class PacienteSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    @DateTimeFormat(pattern = "MM/dd/yyyy")
    private LocalDate fechaNacimiento;

    @NotNull(message = "es obligatorio")
    private String lugarNacimiento;

    @NotNull(message = "es obligatorio")
    private String edad;

    @NotNull(message = "es obligatorio")
    private String callePrincipal;

    @NotNull(message = "es obligatorio")
    private String calleSecundaria;

    @NotNull(message = "es obligatorio")
    private String referenciaLugar;

    private Long usuario;

    @NotNull(message = "es obligatorio")
    private Long persona;

    @NotNull(message = "es obligatorio")
    private Long nacionalidadEtnica;

    @NotNull(message = "es obligatorio")
    private Long barrio;

    @NotNull(message = "es obligatorio")
    private Long contacto;


}
