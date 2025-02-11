package com.ug.ec.dto.medico;

import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import lombok.Data;

import java.io.Serializable;
import java.sql.Blob;

@Data
public class MedicoCreateDto implements Serializable {
    private Long persona;
    private Long usuario;
    private String especialidad;
    private Blob firma;
    private Blob sello;
}
