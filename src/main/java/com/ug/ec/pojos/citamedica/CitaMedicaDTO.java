package com.ug.ec.pojos.citamedica;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.agendamientocita.AgendaCitaSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
public class CitaMedicaDTO implements Serializable {
    private Long id;

    private LocalDate fechaCita;

    private String motivoConsulta;

    private Character estado;

    @JsonIgnoreProperties({"citaMedica"})
    private Set<AgendaCitaSimpleDTO> agendamientoCitas = new HashSet<>();

}
