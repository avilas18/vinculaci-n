package com.ug.ec.controller.apis;

import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteSaveDto;
import com.ug.ec.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paciente")
public class PacienteController {
    @Autowired
    private PacienteService pacienteService;

    @GetMapping(value = "/users")
    private ResponseEntity<List<PacienteDto>> getAllPacientes() {
        return new ResponseEntity<>(
                pacienteService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/users/{id}")
    private ResponseEntity<PacienteDto> getByIdPaciente(@PathVariable Long id) {
        return new ResponseEntity<>(
                pacienteService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping(value = "/users")
    private ResponseEntity<PacienteDto> createPaciente(@RequestBody PacienteSaveDto paciente) {
        return new ResponseEntity<>(
                pacienteService.create(paciente),
                HttpStatus.CREATED
        );
    }

    @PutMapping(value = "/users")
    private ResponseEntity<PacienteDto> updatePaciente(@RequestBody PacienteSaveDto paciente) {
        return new ResponseEntity<>(
                pacienteService.update(paciente),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/users/{id}")
    private ResponseEntity<String> deletePaciente(@PathVariable Long id) {
        pacienteService.delete(id);

        return new ResponseEntity<>(
                "Registro Eliminado",
                HttpStatus.OK
        );
    }
}
