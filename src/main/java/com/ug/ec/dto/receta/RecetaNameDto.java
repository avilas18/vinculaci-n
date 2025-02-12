package com.ug.ec.dto.receta;

import lombok.Data;

import java.io.Serializable;

@Data
public class RecetaNameDto implements Serializable {
    private String observaciones;
    private String indicaciones;
}
