package com.ug.ec.dto.detalle_receta;

import com.ug.ec.dto.medicamento.MedicamentoNameDto;
import com.ug.ec.dto.receta.RecetaNameDto;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class DetalleRecetaSearchDto implements Serializable {
    private String nombreMedicamento;
    private String dosis;
    private String frecuencia;
    private String duracion;
    private String instrucciones;
    private RecetaNameDto receta;
    private Set<MedicamentoNameDto> medicamentos;
}
