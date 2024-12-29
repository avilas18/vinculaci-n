package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class ContactoDto implements Serializable {
    private Long id;
    private String parentezco;
    private Long idPaciente;
    private Long idPersona;
}
