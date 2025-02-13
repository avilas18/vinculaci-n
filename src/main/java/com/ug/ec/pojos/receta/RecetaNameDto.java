package com.ug.ec.pojos.receta;

import lombok.Data;

import java.io.Serializable;

@Data
public class RecetaNameDto implements Serializable {

    // Clase DTO para nombrar receta

    private String observaciones;
    private String indicaciones;
}
