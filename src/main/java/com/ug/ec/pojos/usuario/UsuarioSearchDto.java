package com.ug.ec.pojos.usuario;

import com.ug.ec.pojos.establecimiento.EstablecimientoNameDto;
import com.ug.ec.pojos.rol.RolDto;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class UsuarioSearchDto implements Serializable {
    private String username;
    private EstablecimientoNameDto establecimiento;
    private Set<RolDto> roles;
}
