package com.ug.ec.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;


@Data
public class RegistroCambioDto implements Serializable {
    private Long id;
    private Date fechaRegistro;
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
    private Date fechaCambio;
    private String motivoCambio;
    private Long idPaciente;
}
