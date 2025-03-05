package com.ug.ec.pojos.establecimiento;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.registroadmision.RegistroAdmisionSimpleDTO;
import com.ug.ec.pojos.usuario.UsuarioDTO;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
public class EstablecimientoDTO implements Serializable {
    private Long id;

    private String institucionSistema;

    private String establecimientoSalud;

    private int unicodigo;

    private LocalDateTime fechaCreacion;

    private Character estado;

    @JsonIgnoreProperties({"establecimiento"})
    private Set<UsuarioDTO> usuarios = new HashSet<>();

    private Set<RegistroAdmisionSimpleDTO> registroAdmisiones = new HashSet<>();

}
