package com.ug.ec.controller.apis;

import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaCreateDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaSearchDto;
import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.AgendamientoCitaService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agendamiento-citas")
public class AgendamientoCitaController {
    @Autowired
    private AgendamientoCitaService agendamientoCitaService;

    @GetMapping
    public ResponseEntity<List<AgendamientoCitaDto>> getAllAgendaCitas() {
        return new ResponseEntity<List<AgendamientoCitaDto>>(
                agendamientoCitaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/{id}")
    private ResponseEntity<AgendamientoCitaSearchDto> getByIdAgendaCita(@PathVariable Long id) {
        return new ResponseEntity<>(
                agendamientoCitaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<AgendamientoCitaDto> createAgendaCitas(
            @Valid @RequestBody AgendamientoCitaCreateDto dto,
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
                agendamientoCitaService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<AgendamientoCitaDto> updateAgendaCita(
            @Valid @RequestBody AgendamientoCitaUpdateDto dto,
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
                agendamientoCitaService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteAgendaCita(@PathVariable Long id) {
        agendamientoCitaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
