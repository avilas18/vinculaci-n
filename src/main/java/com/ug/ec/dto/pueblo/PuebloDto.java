package com.ug.ec.dto.pueblo;

import lombok.Data;

import java.io.Serializable;

@Data
public class PuebloDto implements Serializable {
    private Long id;
    private String nombrePueblo;

}
