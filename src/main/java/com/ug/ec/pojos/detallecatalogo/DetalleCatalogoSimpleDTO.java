package com.ug.ec.pojos.detallecatalogo;

import com.ug.ec.pojos.catalogo.CatalogoSimpleDTO;
import lombok.Data;

import java.io.Serializable;

@Data
public class DetalleCatalogoSimpleDTO implements Serializable {
    private Long id;

    private String descripcion;

    private Character estado;

    private CatalogoSimpleDTO catalogo;

}
