package com.ug.ec.pojos.pueblo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class PuebloSaveDTO implements Serializable {
    private Long id;

    @NotNull(message = "es obligatorio")
    private String nombrePueblo;

}
