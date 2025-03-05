package com.ug.ec.pojos.parroquia;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.barrio.BarrioSimpleDTO;
import com.ug.ec.pojos.canton.CantonSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class ParroquiaDTO implements Serializable {
    private Long id;

    private String nombreParroquia;

    private Character estado;

    private CantonSimpleDTO canton;

    @JsonIgnoreProperties({"parroquia"})
    private Set<BarrioSimpleDTO> barrios = new HashSet<>();

}
