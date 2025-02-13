package com.ug.ec.pojos.paciente;

import com.ug.ec.pojos.barrio.BarrioNameDto;
import com.ug.ec.pojos.nacionalidad_etnica.NacionalidadEtnicaNameDto;
import com.ug.ec.pojos.persona.PersonaNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class PacienteSearchDto implements Serializable {
    // DATOS PRINCIPALES DE ENTIDAD PERSONA
    private PersonaNameDto persona;

    // DATOS PRINCIPALES DE ENTIDAD BARRIO
    private BarrioNameDto barrio;

    // DATOS PRINCIPALES DE ENTIDAD NACIONALIDAD ETNICA
    private NacionalidadEtnicaNameDto nacionalidadEtnica;

    // DATOS PRINCIPALES DE ENTIDAD PACIENTE
    private Character condicionEdad;
    private String callePrincipal;
    private String calleSecundaria;
    private String referenciaLugar;

}
