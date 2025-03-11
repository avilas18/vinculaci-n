package com.ug.ec.pojos.provincia;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.canton.CantonSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class ProvinciaDTO implements Serializable {
    private Long id;

    private String nombreProvincia;

    private Character estado;

    @JsonIgnoreProperties({"provincia"})
    private Set<CantonSimpleDTO> cantones = new HashSet<>();

}

