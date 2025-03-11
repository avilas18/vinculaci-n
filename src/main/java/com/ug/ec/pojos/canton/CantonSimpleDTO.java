package com.ug.ec.pojos.canton;

import com.ug.ec.pojos.provincia.ProvinciaSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class CantonSimpleDTO implements Serializable {
    private Long id;

    private String nombreCanton;

    private Character estado;

    private ProvinciaSimpleDTO provincia;

}
