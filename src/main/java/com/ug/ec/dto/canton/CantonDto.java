package com.ug.ec.dto.canton;

import com.ug.ec.dto.provincia.ProvinciaDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class CantonDto implements Serializable {
    private Long id;
    private String nombreCanton;
    private Character estado;
    private ProvinciaDto provincia;
}
