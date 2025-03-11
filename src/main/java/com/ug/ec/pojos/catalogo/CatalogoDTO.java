package com.ug.ec.pojos.catalogo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.detallecatalogo.DetalleCatalogoSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class CatalogoDTO implements Serializable {
    private Long id;

    private String nombreCatalogo;

    private Character estado;

    @JsonIgnoreProperties({"catalogo"})
    private Set<DetalleCatalogoSimpleDTO> detalleCatalogos = new HashSet<>();

}
