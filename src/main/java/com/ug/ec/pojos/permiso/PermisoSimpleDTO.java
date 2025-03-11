package com.ug.ec.pojos.permiso;

import lombok.Data;

import java.io.Serializable;

@Data
public class PermisoSimpleDTO implements Serializable {
    private Long id;

    private String name;

}
