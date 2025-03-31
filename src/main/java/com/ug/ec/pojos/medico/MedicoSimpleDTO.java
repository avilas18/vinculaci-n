package com.ug.ec.pojos.medico;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ug.ec.pojos.persona.PersonaSimpleDTO;
import com.ug.ec.pojos.usuario.UsuarioSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.sql.Blob;

@Data
public class MedicoSimpleDTO implements Serializable {
    private Long id;

    private String especialidad;

    @JsonIgnore
    private Blob firma;

    @JsonIgnore
    private Blob sello;

    private PersonaSimpleDTO persona;

    private UsuarioSimpleDTO usuario;
}
