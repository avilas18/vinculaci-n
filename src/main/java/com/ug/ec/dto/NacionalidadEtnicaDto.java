package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class NacionalidadEtnicaDto implements Serializable {
    private Long id;
    private String nombreNacionalidadEtnica;
    private char estado;
    private PuebloDto pueblo;
}
