package com.ug.ec.pojos.contacto;

import com.ug.ec.pojos.paciente.PacienteNameDto;
import com.ug.ec.pojos.persona.PersonaNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ContactoSearchDto implements Serializable {
    private String parentezco;
    private PersonaNameDto persona;
    private PacienteNameDto paciente;

}
