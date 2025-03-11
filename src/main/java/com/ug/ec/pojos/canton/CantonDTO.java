package com.ug.ec.pojos.canton;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.parroquia.ParroquiaSimpleDTO;
import com.ug.ec.pojos.provincia.ProvinciaSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class CantonDTO implements Serializable {
    private Long id;

    private String nombreCanton;

    private Character estado;

    private ProvinciaSimpleDTO provincia;

    @JsonIgnoreProperties({"canton"})
    private Set<ParroquiaSimpleDTO> parroquias = new HashSet<>();

}
