package com.ug.ec.pojos.medico;

import com.ug.ec.pojos.persona.PersonaNameDto;
import com.ug.ec.pojos.usuario.UsuarioNameDto;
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
