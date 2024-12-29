package com.ug.ec.dto.usuario;

import com.ug.ec.dto.EstablecimientoDto;
import com.ug.ec.dto.RolDto;
import lombok.Data;

import java.util.Set;

@Data
public class UsuarioSaveDto {
    private Long id;
    private String nombreUsuario;
    private String contrasena;
    private Set<RolDto> roles;
    private EstablecimientoDto establecimiento;
}
