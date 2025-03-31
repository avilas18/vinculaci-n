package com.ug.ec.pojos.medico;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.agendamientocita.AgendaCitaSimpleDTO;
import com.ug.ec.pojos.expedientediagnostico.ExpedienteDiagnosticoSimpleDTO;
import com.ug.ec.pojos.persona.PersonaSimpleDTO;
import com.ug.ec.pojos.usuario.UsuarioSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.sql.Blob;
import java.util.HashSet;
import java.util.Set;

@Data
public class MedicoDTO implements Serializable {
    private Long id;

    private String especialidad;

    @JsonIgnore
    private Blob firma;

    @JsonIgnore
    private Blob sello;

    private PersonaSimpleDTO persona;

    private UsuarioSimpleDTO usuario;

    @JsonIgnoreProperties({"medico"})
    private Set<AgendaCitaSimpleDTO> agendamientoCitas = new HashSet<>();

    @JsonIgnoreProperties({"medico"})
    private Set<ExpedienteDiagnosticoSimpleDTO> expedienteDiagnosticos = new HashSet<>();

}
