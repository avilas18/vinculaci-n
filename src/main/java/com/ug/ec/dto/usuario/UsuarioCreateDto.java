package com.ug.ec.dto.usuario;

import com.ug.ec.dto.establecimiento.EstablecimientoDto;
import com.ug.ec.dto.rol.RolDto;
import lombok.Data;

import java.util.Set;

@Data
public class UsuarioCreateDto {
    private String username;
    private String password;
    private Set<Long> roles;
    private Long establecimiento;
}
