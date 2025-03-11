package com.ug.ec.pojos.rol;

import com.ug.ec.utils.RolEnum;
import lombok.Data;

import java.io.Serializable;

@Data
public class RolSimpleDTO implements Serializable {
    private Long id;

    private RolEnum name;

}
