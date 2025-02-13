package com.ug.ec.pojos.paciente;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class PacienteUpdateDto implements Serializable {
    private Long id;
    private LocalDate fechaNacimiento;
    private String lugarNacimiento;
    private Character condicionEdad;
    private String callePrincipal;
    private String calleSecundaria;
    private String referenciaLugar;
    private Long persona;
    private Long nacionalidadEtnica;
    private Long barrio;
}
