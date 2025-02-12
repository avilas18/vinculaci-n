package com.ug.ec.dto.parroquia;

import com.ug.ec.dto.canton.CantonNameDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ParroquiaSearchDto implements Serializable {
    private String nombreParroquia;
    private CantonNameDto canton;
}
