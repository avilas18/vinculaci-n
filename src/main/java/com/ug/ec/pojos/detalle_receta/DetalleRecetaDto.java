package com.ug.ec.pojos.detalle_receta;

import com.ug.ec.pojos.medicamento.MedicamentoDto;
import com.ug.ec.pojos.receta.RecetaDto;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class DetalleRecetaDto implements Serializable {
    private Long id;
    private String nombreMedicamento;
    private String dosis;
    private String frecuencia;
    private String duracion;
    private String instrucciones;
    private RecetaDto receta;
    private Set<MedicamentoDto> medicamentos;
}
