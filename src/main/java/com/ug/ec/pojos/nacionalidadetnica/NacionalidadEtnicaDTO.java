package com.ug.ec.pojos.nacionalidadetnica;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import com.ug.ec.pojos.pueblo.PuebloSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class NacionalidadEtnicaDTO implements Serializable {
    private Long id;

    private String nombreNacionalidadEtnica;

    private Character estado;

    private PuebloSimpleDTO pueblo;

    @JsonIgnoreProperties({"nacionalidadEtnica"})
    private Set<PacienteSimpleDTO> pacientes = new HashSet<>();

}
