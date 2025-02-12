package com.ug.ec.dto.registro_cambio;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

@Data
public class RegistroCambioDto implements Serializable {
    private Long id;
    private LocalDate fechaRegistro;
    private String telefono;
    private int idProvincia;
    private int idCanton;
    private int idParroquia;
    private int idBarrio;
    private String callePrincipal;
    private String calleSecundaria;
    private String referenciaLugar;
    private int idSexo;
    private int idNacionalidad;
    private int idNacionalidadEtnica;
    private int idAutoidentificacionEtnica;
    private int idPueblo;
    private int idTipoIdentificacion;
    private int idEstadoCivil;
    private int idEstadoNivelEducacion;
    private int idNivelEducacion;
    private int idTipoEmpresaTrabajo;
    private int idSeguroSaludPrincipal;
    private int idTipoBonoRecibe;
    private LocalDate fechaCambio;
    private String motivoCambio;
    private Long idPaciente;
}
