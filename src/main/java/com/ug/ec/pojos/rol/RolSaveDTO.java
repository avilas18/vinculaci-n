package com.ug.ec.pojos.rol;

import com.ug.ec.utils.RolEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class RolSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private RolEnum name;

    //    @NotNull(message = "es obligatorio")
    private Set<Long> permisos;
}