package com.ug.ec.controller.apis;

import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteCreateDto;
import com.ug.ec.dto.paciente.PacienteSearchDto;
import com.ug.ec.dto.paciente.PacienteUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.PacienteService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {
    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public ResponseEntity<List<PacienteDto>> getAllPacientes() {
        return new ResponseEntity<>(
                pacienteService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteSearchDto> getByIdPaciente(@PathVariable Long id) {
        return new ResponseEntity<>(
                pacienteService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<PacienteDto> createPaciente(
            @Valid @RequestBody PacienteCreateDto dto,
            BindingResult result
    ) throws CustomException {

        if(result.hasFieldErrors()) {
            throw new CustomException(
                    "Error de campos",
                    ValidationBindingResult.getValidationErrors(result),
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        return new ResponseEntity<>(
                pacienteService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<PacienteDto> updatePaciente(
            @RequestBody PacienteUpdateDto dto,
            BindingResult result
    ) throws CustomException {

        if(result.hasFieldErrors()) {
            throw new CustomException(
                    "Error de campos",
                    ValidationBindingResult.getValidationErrors(result),
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        return new ResponseEntity<>(
                pacienteService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaciente(@PathVariable Long id) {
        pacienteService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
