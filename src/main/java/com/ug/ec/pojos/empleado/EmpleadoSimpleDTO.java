package com.ug.ec.pojos.empleado;

import com.ug.ec.pojos.persona.PersonaSimpleDTO;
import com.ug.ec.pojos.usuario.UsuarioSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class EmpleadoSimpleDTO implements Serializable {
    private Long id;

    private PersonaSimpleDTO persona;

    private UsuarioSimpleDTO usuario;
}
