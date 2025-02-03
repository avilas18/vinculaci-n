package com.ug.ec.dto.medico;

import com.ug.ec.dto.PersonaDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import lombok.Data;

import java.io.Serializable;
import java.sql.Blob;
import java.time.LocalDateTime;

@Data
public class MedicoSaveDto implements Serializable {
    private Long id;
    private String especialidad;
    private Blob firma;
    private Blob sello;
    private String estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private PersonaDto persona;
    private UsuarioDto usuario;
}
