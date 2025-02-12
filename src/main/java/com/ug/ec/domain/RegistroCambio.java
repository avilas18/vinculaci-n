package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

@Data
@Entity
@Table(name = "registro_cambios")
public class RegistroCambio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro_cambio")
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

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_paciente")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Paciente paciente;

}
