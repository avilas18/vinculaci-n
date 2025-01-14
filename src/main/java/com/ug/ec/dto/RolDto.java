package com.ug.ec.dto;

import com.ug.ec.utils.RolEnum;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class RolDto implements Serializable {
    private Long id;
    private RolEnum name;
    private Set<PermisoDto> permisos;
}
