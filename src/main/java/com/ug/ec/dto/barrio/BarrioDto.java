package com.ug.ec.dto.barrio;

import com.ug.ec.dto.parroquia.ParroquiaDto;
import lombok.Data;

import java.io.Serializable;

@Data
public class BarrioDto implements Serializable {
    private Long id;
    private String nombreBarrio;
    private Character estado;
    private ParroquiaDto parroquia;
}
