package com.ug.ec.pojos.medico;

import lombok.Data;

import java.io.Serializable;
import java.sql.Blob;

@Data
public class MedicoUpdateDto implements Serializable {
    private Long id;
    private Long persona;
    private Long usuario;
    private String especialidad;
    private Blob firma;
    private Blob sello;
}
