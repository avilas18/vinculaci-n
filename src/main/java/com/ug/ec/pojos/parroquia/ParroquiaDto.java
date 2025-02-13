package com.ug.ec.pojos.parroquia;

import com.ug.ec.pojos.canton.CantonDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ParroquiaDto implements Serializable {
    private Long id;
    private String nombreParroquia;
    private Character estado;
    private CantonDto canton;

}
