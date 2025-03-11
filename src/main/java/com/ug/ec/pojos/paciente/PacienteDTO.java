package com.ug.ec.pojos.paciente;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.agendamientocita.AgendaCitaSimpleDTO;
import com.ug.ec.pojos.autoidetnica.AutoIdentidadEtnicaSimpleDTO;
import com.ug.ec.pojos.barrio.BarrioSimpleDTO;
import com.ug.ec.pojos.contacto.ContactoSimpleDTO;
import com.ug.ec.pojos.detallecatalogo.DetalleCatalogoSimpleDTO;
import com.ug.ec.pojos.expediente.ExpedienteSimpleDTO;
import com.ug.ec.pojos.nacionalidadetnica.NacionalidadEtnicaSimpleDTO;
import com.ug.ec.pojos.persona.PersonaSimpleDTO;
import com.ug.ec.pojos.receta.RecetaSimpleDTO;
import com.ug.ec.pojos.usuario.UsuarioSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
public class PacienteDTO implements Serializable {
    private Long id;

    private LocalDate fechaNacimiento;

    private String lugarNacimiento;

    private String edad;

    private String callePrincipal;

    private String calleSecundaria;

    private String referenciaLugar;

    private UsuarioSimpleDTO usuario;

    private PersonaSimpleDTO persona;

    private NacionalidadEtnicaSimpleDTO nacionalidadEtnica;

    private BarrioSimpleDTO barrio;

    @JsonIgnoreProperties({"paciente"})
    private Set<AgendaCitaSimpleDTO> agendamientoCitas = new HashSet<>();

    @JsonIgnoreProperties({"paciente"})
    private Set<ExpedienteSimpleDTO> expedientes = new HashSet<>();

    @JsonIgnoreProperties({"paciente","expedienteDiagnostico"})
    private Set<RecetaSimpleDTO> recetas = new HashSet<>();

    @JsonIgnoreProperties({"paciente"})
    private Set<AutoIdentidadEtnicaSimpleDTO> autoidentificacionesEtnicas = new HashSet<>();

    @JsonIgnoreProperties({"paciente"})
    private Set<ContactoSimpleDTO> contactos = new HashSet<>();

    private Set<DetalleCatalogoSimpleDTO> detalleCatalogos = new HashSet<>();

}