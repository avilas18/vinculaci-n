package com.ug.ec.pojos.provincia;

import lombok.Data;

import java.io.Serializable;

@Data
public class ProvinciaSimpleDTO implements Serializable {
    private Long id;

    private String nombreProvincia;

    private Character estado;
}
