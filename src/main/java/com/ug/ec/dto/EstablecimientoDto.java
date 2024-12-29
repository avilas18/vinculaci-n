package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class EstablecimientoDto implements Serializable {
    private Long id;
    private String institucionDelSistema;
    private String establecimientoDeSalud;
    private int uncodigo;
    private Date fechaCreacion;
    private char estado;
}
