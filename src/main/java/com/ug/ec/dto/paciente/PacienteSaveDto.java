package com.ug.ec.dto.paciente;

import com.ug.ec.dto.BarrioDto;
import com.ug.ec.dto.NacionalidadEtnicaDto;
import com.ug.ec.dto.PersonaDto;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class PacienteSaveDto implements Serializable {
    private Long id;
    private Date fechaNacimiento;
    private String lugarNacimiento;
    private char condicionEdad;
    private String callePrincipal;
    private String calleSecundaria;
    private String referenciaLugar;
    private PersonaDto persona;
    private NacionalidadEtnicaDto nacionalidadEtnica;
    private BarrioDto barrio;
}
