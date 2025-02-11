package com.ug.ec.dto.empleado;

import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class EmpleadoDto implements Serializable {
    private Long id;
    private PersonaDto persona;
    private UsuarioDto usuario;
}
