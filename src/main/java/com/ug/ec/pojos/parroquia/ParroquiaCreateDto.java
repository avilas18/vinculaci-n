package com.ug.ec.pojos.parroquia;

import lombok.Data;

import java.io.Serializable;

@Data
public class ParroquiaCreateDto implements Serializable {
    private String nombreParroquia;
    private Character estado;
    private Long canton;
}
