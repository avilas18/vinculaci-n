package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class ProvinciaDto implements Serializable {
    private Long id;
    private String nombreProvincia;
    private char estado;

}

