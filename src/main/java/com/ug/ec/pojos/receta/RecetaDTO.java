package com.ug.ec.pojos.receta;

import com.ug.ec.pojos.detallereceta.DetalleRecetaSimpleDTO;
import com.ug.ec.pojos.expedientediagnostico.ExpedienteDiagnosticoSimpleDTO;
import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class RecetaDTO implements Serializable {
	private Long id;

    private String observaciones;

    private Character estado;

    private String indicaciones;

    private PacienteSimpleDTO paciente;

    private ExpedienteDiagnosticoSimpleDTO expedienteDiagnostico;

    private Set<DetalleRecetaSimpleDTO> detalleRecetas = new HashSet<>();

}
