package com.ug.ec.pojos.registroadmision;

import com.ug.ec.pojos.establecimiento.EstablecimientoSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionDTO implements Serializable {
    private Long id;

    private LocalDateTime fechaAdmision;

    private String observacion;

    private EstablecimientoSimpleDTO establecimiento;

}
