package com.ug.ec.pojos.nacionalidad_etnica;

import com.ug.ec.pojos.pueblo.PuebloDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class NacionalidadEtnicaDto implements Serializable {
    private Long id;
    private String nombreNacionalidadEtnica;
    private Character estado;
    private PuebloDto pueblo;
}
