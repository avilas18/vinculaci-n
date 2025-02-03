package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class ParroquiaDto implements Serializable {
    private Long id;
    private String nombreParroquia;
    private char estado;
    private CantonDto canton;

}
