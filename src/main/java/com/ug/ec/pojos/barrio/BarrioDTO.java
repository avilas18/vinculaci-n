package com.ug.ec.pojos.barrio;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import com.ug.ec.pojos.parroquia.ParroquiaSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class BarrioDTO implements Serializable {
    private Long id;

    private String nombreBarrio;

    private Character estado;

    private ParroquiaSimpleDTO parroquia;

    @JsonIgnoreProperties({"barrio"})
    private Set<PacienteSimpleDTO> pacientes = new HashSet<>();

}
