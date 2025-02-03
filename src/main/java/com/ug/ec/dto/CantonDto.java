package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class CantonDto implements Serializable {
    private Long id;
    private String nombreCanton;
    private char estado;
    private ProvinciaDto provincia;
}
