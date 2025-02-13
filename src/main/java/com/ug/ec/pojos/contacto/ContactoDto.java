package com.ug.ec.pojos.contacto;

import com.ug.ec.pojos.paciente.PacienteDto;
import com.ug.ec.pojos.persona.PersonaDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ContactoDto implements Serializable {
    private Long id;
    private String parentezco;
    private PacienteDto paciente;
    private PersonaDto persona;
}
