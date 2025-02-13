package com.ug.ec.pojos.empleado;

import com.ug.ec.pojos.persona.PersonaDto;
import com.ug.ec.pojos.usuario.UsuarioDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class EmpleadoDto implements Serializable {
    private Long id;
    private PersonaDto persona;
    private UsuarioDto usuario;
}
