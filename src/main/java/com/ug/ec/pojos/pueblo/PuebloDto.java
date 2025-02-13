package com.ug.ec.pojos.pueblo;

import lombok.Data;

import java.io.Serializable;

@Data
public class PuebloDto implements Serializable {

    // Clase DTO para representar la información del pueblo

    private Long id;
    private String nombrePueblo;

}
