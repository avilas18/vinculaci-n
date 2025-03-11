package com.ug.ec.pojos.autoidetnica;

import lombok.Data;

import java.io.Serializable;

@Data
public class AutoIdentidadEtnicaSimpleDTO implements Serializable {
    private Long id;

    private String nombreIdentidadEtnica;

    private Character estado;
}
