package com.ug.ec.dto;
import java.io.Serializable;
import java.util.Date;

public class ExpedienteDiagnosticoDto implements Serializable {
    private Long idExpediente;
    private Long idMedico;
    private String edad;
    private String peso;
    private String altura;
    private String presionArteriar;
    private Date fechaCreacion;
}
