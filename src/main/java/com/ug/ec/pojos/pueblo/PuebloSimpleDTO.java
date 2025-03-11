package com.ug.ec.pojos.pueblo;

import lombok.Data;

import java.io.Serializable;

@Data
public class PuebloSimpleDTO implements Serializable {
    private Long id;

    private String nombrePueblo;

}
