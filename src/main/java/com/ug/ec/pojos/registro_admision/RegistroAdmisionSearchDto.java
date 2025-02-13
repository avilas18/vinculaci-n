package com.ug.ec.pojos.registro_admision;

import com.ug.ec.pojos.establecimiento.EstablecimientoNameDto;
import com.ug.ec.pojos.usuario.UsuarioNameDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionSearchDto implements Serializable {

    // Clase DTO para buscar registros de admision
    private LocalDateTime fechaAdmision;
    private String observacion;
    private UsuarioNameDto usuario;
    private EstablecimientoNameDto establecimiento;
}
