package com.ug.ec.pojos.registroadmision;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class RegistroAdmisionSimpleDTO implements Serializable {
    private Long id;

    private LocalDateTime fechaAdmision;

    private String observacion;

}
