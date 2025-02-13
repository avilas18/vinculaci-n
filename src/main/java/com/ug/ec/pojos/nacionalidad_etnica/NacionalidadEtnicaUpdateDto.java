package com.ug.ec.pojos.nacionalidad_etnica;

import lombok.Data;

import java.io.Serializable;

@Data
public class NacionalidadEtnicaUpdateDto implements Serializable {
    private Long id;
    private String nombreNacionalidadEtnica;
    private Character estado;
    private Long pueblo;
}
