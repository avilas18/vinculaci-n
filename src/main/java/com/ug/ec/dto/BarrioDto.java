package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class BarrioDto implements Serializable {
    private Long id;
    private String nombreBarrio;
    private char estado;
    private ParroquiaDto parroquia;
}
