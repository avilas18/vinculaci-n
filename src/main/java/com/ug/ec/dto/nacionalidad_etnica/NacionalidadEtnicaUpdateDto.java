package com.ug.ec.dto.nacionalidad_etnica;

import com.ug.ec.dto.pueblo.PuebloDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class NacionalidadEtnicaUpdateDto implements Serializable {
    private Long id;
    private String nombreNacionalidadEtnica;
    private Character estado;
    private Long pueblo;
}
