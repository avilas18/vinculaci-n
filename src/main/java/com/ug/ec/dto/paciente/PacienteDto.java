package com.ug.ec.dto.paciente;

import lombok.Data;

import java.io.Serializable;

@Data
public class PacienteDto implements Serializable {
    private Long id;

    // DATOS PRINCIPALES DE ENTIDAD PERSONA
    private String primerApellido;
    private String segundoApellido;
    private String primerNombre;
    private String cedula;

    // DATOS PRINCIPALES DE ENTIDAD BARRIO
    private String nombreBarrio;

    // DATOS PRINCIPALES DE ENTIDAD NACIONALIDAD ETNICA
    private String nombreNacionalidadEtnica;

    // DATOS PRINCIPALES DE ENTIDAD PACIENTE
    private char condicionEdad;
    private String callePrincipal;
    private String calleSecundaria;
    private String referenciaLugar;

}