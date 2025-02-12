package com.ug.ec.dto.parroquia;

import com.ug.ec.dto.canton.CantonDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class ParroquiaCreateDto implements Serializable {
    private String nombreParroquia;
    private Character estado;
    private Long canton;
}
