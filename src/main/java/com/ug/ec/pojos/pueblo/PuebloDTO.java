package com.ug.ec.pojos.pueblo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.nacionalidadetnica.NacionalidadEtnicaSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class PuebloDTO implements Serializable {
    private Long id;

    private String nombrePueblo;

    @JsonIgnoreProperties({"pueblo"})
    private Set<NacionalidadEtnicaSimpleDTO> nacionalidadEtnicas = new HashSet<>();

}
