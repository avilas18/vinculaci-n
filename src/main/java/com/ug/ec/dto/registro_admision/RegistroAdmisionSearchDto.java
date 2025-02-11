package com.ug.ec.dto.registro_admision;

import com.ug.ec.dto.establecimiento.EstablecimientoDto;
import com.ug.ec.dto.establecimiento.EstablecimientoNameDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import com.ug.ec.dto.usuario.UsuarioNameDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionSearchDto implements Serializable {
    private LocalDateTime fechaAdmision;
    private String observacion;
    private UsuarioNameDto usuario;
    private EstablecimientoNameDto establecimiento;
}
