package com.ug.ec.pojos.medico;

import com.ug.ec.pojos.persona.PersonaDto;
import com.ug.ec.pojos.usuario.UsuarioDto;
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
