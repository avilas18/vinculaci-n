package com.ug.ec.pojos.rol;

import com.ug.ec.pojos.permiso.PermisoSimpleDTO;
import com.ug.ec.pojos.usuario.UsuarioSimpleDTO;
import com.ug.ec.utils.RolEnum;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class RolDTO implements Serializable {
    private Long id;

    private RolEnum name;

    private Set<PermisoSimpleDTO> permisos = new HashSet<>();

    private Set<UsuarioSimpleDTO> usuarios = new HashSet<>();

}
