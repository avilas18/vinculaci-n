package com.ug.ec.pojos.empleado;

import com.ug.ec.pojos.persona.PersonaNameDto;
import com.ug.ec.pojos.usuario.UsuarioNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class EmpleadoSearchDto implements Serializable {
    private UsuarioNameDto usuario;
    private PersonaNameDto persona;
}
