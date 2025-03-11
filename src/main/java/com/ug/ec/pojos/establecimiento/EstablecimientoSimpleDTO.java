package com.ug.ec.pojos.establecimiento;

import lombok.Data;

import java.io.Serializable;

@Data
public class EstablecimientoSimpleDTO implements Serializable {
    private Long id;

    private String institucionSistema;

    private String establecimientoSalud;

    private int unicodigo;

    private Character estado;
}
