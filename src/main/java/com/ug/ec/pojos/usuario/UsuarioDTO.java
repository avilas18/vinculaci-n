package com.ug.ec.pojos.usuario;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ug.ec.pojos.empleado.EmpleadoSimpleDTO;
import com.ug.ec.pojos.establecimiento.EstablecimientoSimpleDTO;
import com.ug.ec.pojos.medico.MedicoSimpleDTO;
import com.ug.ec.pojos.paciente.PacienteSimpleDTO;
import com.ug.ec.pojos.rol.RolDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class UsuarioDTO implements Serializable {
    private Long id;

    private String username;

    private String password;

    private EstablecimientoSimpleDTO establecimiento;

    @JsonIgnoreProperties({"usuario"})
    private PacienteSimpleDTO paciente;

    @JsonIgnoreProperties({"usuario"})
    private MedicoSimpleDTO medico;

    @JsonIgnoreProperties({"usuario"})
    private EmpleadoSimpleDTO empleado;

    @JsonIgnoreProperties({"usuarios"})
    private Set<RolDTO> roles = new HashSet<>();


}
