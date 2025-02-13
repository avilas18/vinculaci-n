package com.ug.ec.pojos.nacionalidad_etnica;

import lombok.Data;

import java.io.Serializable;

@Data
public class NacionalidadEtnicaCreateDto implements Serializable {
    private String nombreNacionalidadEtnica;
    private Character estado;
    private Long pueblo;
}
