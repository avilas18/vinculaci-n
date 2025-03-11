package com.ug.ec.pojos.registrocambio;

import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class RegistroCambioDTO implements Serializable {
    private Long id;

    private LocalDate fechaRegistro;

    private String telefono;

    private Long idProvincia;

    private Long idCanton;

    private Long idParroquia;

    private Long idBarrio;

    private String callePrincipal;

    private String calleSecundaria;

    private String referenciaLugar;

    private Long idSexo;

    private Long idNacionalidad;

    private Long idNacionalidadEtnica;

    private Long idAutoidentificacionEtnica;

    private Long idPueblo;

    private Long idTipoIdentificacion;

    private Long idEstadoCivil;

    private Long idEstadoNivelEducacion;

    private Long idNivelEducacion;

    private Long idTipoEmpresaTrabajo;

    private Long idSeguroSaludPrincipal;

    private Long idTipoBonoRecibe;

    private LocalDate fechaCambio;

    private String motivoCambio;

    private PacienteSimpleDTO paciente;

}
