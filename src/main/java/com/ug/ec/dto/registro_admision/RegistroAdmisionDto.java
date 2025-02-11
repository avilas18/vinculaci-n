package com.ug.ec.dto.registro_admision;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.ug.ec.domain.Establecimiento;
import com.ug.ec.dto.establecimiento.EstablecimientoDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import lombok.Data;

@Data
public class RegistroAdmisionDto implements Serializable {
    private Long id;
    private LocalDateTime fechaAdmision;
    private String observacion;
    private UsuarioDto usuario;
    private EstablecimientoDto establecimiento;
}
