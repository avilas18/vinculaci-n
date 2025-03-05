package com.ug.ec.pojos.expediente;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.expedientediagnostico.ExpedienteDiagnosticoSimpleDTO;
import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class ExpedienteDTO implements Serializable {
    private Long id;

    private String observaciones;

    private Character estado;

    private PacienteSimpleDTO paciente;

    @JsonIgnoreProperties({"expediente"})
    private Set<ExpedienteDiagnosticoSimpleDTO> expedienteDiagnosticos = new HashSet<>();
}
