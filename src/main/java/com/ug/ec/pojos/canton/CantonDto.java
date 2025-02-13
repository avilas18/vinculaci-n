package com.ug.ec.pojos.canton;

import com.ug.ec.pojos.provincia.ProvinciaDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class CantonDto implements Serializable {
    private Long id;
    private String nombreCanton;
    private Character estado;
    private ProvinciaDto provincia;
}
