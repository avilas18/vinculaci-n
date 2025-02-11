package com.ug.ec.dto.parroquia;

import lombok.Data;

import java.io.Serializable;

@Data
public class ParroquiaUpdateDto implements Serializable {
    private Long id;
    private String nombreParroquia;
    private Character estado;
    private Long canton;
}
