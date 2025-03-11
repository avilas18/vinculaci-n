package com.ug.ec.pojos.barrio;

import com.ug.ec.pojos.parroquia.ParroquiaSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class BarrioSimpleDTO implements Serializable {
    private Long id;

    private String nombreBarrio;

    private Character estado;

    private ParroquiaSimpleDTO parroquia;

}
