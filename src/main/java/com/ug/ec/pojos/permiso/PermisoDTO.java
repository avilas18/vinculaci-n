package com.ug.ec.pojos.permiso;

import com.ug.ec.pojos.rol.RolSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class PermisoDTO implements Serializable {
    private Long id;

    private String name;

    private Set<RolSimpleDTO> roles = new HashSet<>();

}
