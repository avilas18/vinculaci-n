package com.ug.ec.pojos.detallereceta;

import com.ug.ec.pojos.medicamento.MedicamentoSimpleDTO;
import com.ug.ec.pojos.receta.RecetaSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class DetalleRecetaDTO implements Serializable {
    private Long id;

    private String nombreMedicamento;

    private String dosis;

    private String frecuencia;

    private String duracion;

    private String instrucciones;

    private RecetaSimpleDTO receta;

    private Set<MedicamentoSimpleDTO> medicamentos = new HashSet<>();

}
