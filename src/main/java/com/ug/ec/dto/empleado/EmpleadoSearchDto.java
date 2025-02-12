package com.ug.ec.dto.empleado;

import com.ug.ec.dto.persona.PersonaNameDto;
import com.ug.ec.dto.usuario.UsuarioNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class EmpleadoSearchDto implements Serializable {
    private UsuarioNameDto usuario;
    private PersonaNameDto persona;
}
