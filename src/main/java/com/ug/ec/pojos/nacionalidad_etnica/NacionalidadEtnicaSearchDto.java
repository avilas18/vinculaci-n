package com.ug.ec.pojos.nacionalidad_etnica;

import lombok.Data;

import java.io.Serializable;

@Data
public class NacionalidadEtnicaSearchDto implements Serializable {
    private String nombreNacionalidadEtnica;
    private String pueblo;
}
