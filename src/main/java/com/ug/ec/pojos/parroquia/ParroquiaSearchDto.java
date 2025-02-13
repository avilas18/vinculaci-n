package com.ug.ec.pojos.parroquia;

import com.ug.ec.pojos.canton.CantonNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ParroquiaSearchDto implements Serializable {
    private String nombreParroquia;
    private CantonNameDto canton;
}
