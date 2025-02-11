package com.ug.ec.dto.medico;

import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.dto.persona.PersonaNameDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import com.ug.ec.dto.usuario.UsuarioNameDto;
import lombok.Data;

import java.io.Serializable;
import java.sql.Blob;

@Data
public class MedicoSearchDto implements Serializable {
    private Long id;
    private PersonaNameDto persona;
    private UsuarioNameDto usuario;
    private String especialidad;
    private Blob firma;
    private Blob sello;
}
