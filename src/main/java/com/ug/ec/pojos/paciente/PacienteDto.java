package com.ug.ec.pojos.paciente;

import com.ug.ec.pojos.barrio.BarrioDto;
import com.ug.ec.pojos.nacionalidad_etnica.NacionalidadEtnicaDto;
import com.ug.ec.pojos.persona.PersonaDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class PacienteDto implements Serializable {
    private Long id;
    private LocalDate fechaNacimiento;
    private String lugarNacimiento;
    private Character condicionEdad;
    private String callePrincipal;
    private String calleSecundaria;
    private String referenciaLugar;
    private PersonaDto persona;
    private NacionalidadEtnicaDto nacionalidadEtnica;
    private BarrioDto barrio;
}