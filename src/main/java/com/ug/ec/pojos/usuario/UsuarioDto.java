package com.ug.ec.pojos.usuario;

import com.ug.ec.pojos.establecimiento.EstablecimientoDto;
import com.ug.ec.pojos.rol.RolDto;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class UsuarioDto implements Serializable {

    private Long id;

    // DATOS PRINCIPALES ENTIDAD USUARIO

    private String username;

    private String password;

    // DATOS PRINCIPALES ENTIDAD ESTABLECIMIENTO

    private EstablecimientoDto establecimiento;

    // DATOS DEL ROL

    private Set<RolDto> roles;

}
