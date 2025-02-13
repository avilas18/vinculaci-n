package com.ug.ec.pojos.registro_admision;

import com.ug.ec.pojos.establecimiento.EstablecimientoDto;
import com.ug.ec.pojos.usuario.UsuarioDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionDto implements Serializable {

    // Clase DTO para crear registros

    private Long id;
    private LocalDateTime fechaAdmision;
    private String observacion;
    private UsuarioDto usuario;
    private EstablecimientoDto establecimiento;
}
