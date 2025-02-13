package com.ug.ec.pojos.establecimiento;

import lombok.Data;

import java.io.Serializable;

@Data
public class EstablecimientoNameDto implements Serializable {
    private String institucionSistema;
    private String establecimientoSalud;
}
