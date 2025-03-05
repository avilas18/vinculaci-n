package com.ug.ec.pojos.nacionalidadetnica;

import com.ug.ec.pojos.pueblo.PuebloSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class NacionalidadEtnicaSimpleDTO implements Serializable {
    private Long id;

    private String nombreNacionalidadEtnica;

    private Character estado;

    private PuebloSimpleDTO pueblo;
}
