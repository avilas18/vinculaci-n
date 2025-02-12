package com.ug.ec.dto.contacto;

import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.persona.PersonaDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ContactoDto implements Serializable {
    private Long id;
    private String parentezco;
    private PacienteDto paciente;
    private PersonaDto persona;
}
