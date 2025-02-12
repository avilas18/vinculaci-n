package com.ug.ec.dto.contacto;

import com.ug.ec.dto.paciente.PacienteNameDto;
import com.ug.ec.dto.persona.PersonaNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ContactoSearchDto implements Serializable {
    private String parentezco;
    private PersonaNameDto persona;
    private PacienteNameDto paciente;

}
