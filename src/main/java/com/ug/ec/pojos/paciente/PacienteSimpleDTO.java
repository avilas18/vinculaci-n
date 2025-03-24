package com.ug.ec.pojos.paciente;

import com.ug.ec.pojos.barrio.BarrioSimpleDTO;
import com.ug.ec.pojos.contacto.ContactoSimpleDTO;
import com.ug.ec.pojos.nacionalidadetnica.NacionalidadEtnicaSimpleDTO;
import com.ug.ec.pojos.persona.PersonaSimpleDTO;
import com.ug.ec.pojos.usuario.UsuarioSimpleDTO;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class PacienteSimpleDTO implements Serializable {
    private Long id;

    private LocalDate fechaNacimiento;

    private String lugarNacimiento;

    private String edad;

    private String callePrincipal;

    private String calleSecundaria;

    private String referenciaLugar;

    private UsuarioSimpleDTO usuario;

    private PersonaSimpleDTO persona;

    private BarrioSimpleDTO barrio;

    private NacionalidadEtnicaSimpleDTO nacionalidadEtnica;

    private ContactoSimpleDTO contacto;  // Agrega el campo de contacto

}
