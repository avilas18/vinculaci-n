package com.ug.ec.pojos.rol;

import com.ug.ec.pojos.permiso.PermisoDto;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class RolDto implements Serializable {

    // Clase DTO para asignar Rol

    private Long id;
    private String name;
    private Set<PermisoDto> permisos;
}
