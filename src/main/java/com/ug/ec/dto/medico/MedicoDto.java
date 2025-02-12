package com.ug.ec.dto.medico;

import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import lombok.Data;

import java.io.Serializable;
import java.sql.Blob;

@Data
public class MedicoDto implements Serializable {
    private Long id;
    private PersonaDto persona;
    private UsuarioDto usuario;
    private String especialidad;
    private Blob firma;
    private Blob sello;
}
