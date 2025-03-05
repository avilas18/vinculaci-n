package com.ug.ec.pojos.catalogo;

import lombok.Data;

import java.io.Serializable;

@Data
public class CatalogoSimpleDTO implements Serializable {
    private Long id;

    private String nombreCatalogo;

    private Character estado;
}
