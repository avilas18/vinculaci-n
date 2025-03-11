package com.ug.ec.pojos.contacto;

import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import com.ug.ec.pojos.persona.PersonaSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class ContactoSimpleDTO implements Serializable {
    private Long id;

    private String parentezco;

    private PersonaSimpleDTO persona;

    private PacienteSimpleDTO paciente;
}
