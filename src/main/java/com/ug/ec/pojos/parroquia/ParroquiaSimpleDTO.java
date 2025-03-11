package com.ug.ec.pojos.parroquia;

import com.ug.ec.pojos.canton.CantonSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class ParroquiaSimpleDTO implements Serializable {
    private Long id;

    private String nombreParroquia;

    private Character estado;

    private CantonSimpleDTO canton;

}
