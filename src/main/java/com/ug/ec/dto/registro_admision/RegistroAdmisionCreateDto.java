package com.ug.ec.dto.registro_admision;

import com.ug.ec.dto.establecimiento.EstablecimientoDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionCreateDto implements Serializable {
    private LocalDateTime fechaAdmision;
    private String observacion;
    private Long usuario;
    private Long establecimiento;
}
