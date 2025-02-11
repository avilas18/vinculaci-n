package com.ug.ec.controller.apis;

import com.ug.ec.dto.expediente.ExpedienteCreateDto;
import com.ug.ec.dto.expediente.ExpedienteDto;
import com.ug.ec.dto.expediente.ExpedienteSearchDto;
import com.ug.ec.dto.expediente.ExpedienteUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.ExpedienteService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expedientes")
public class ExpedienteController {

    @Autowired
    private ExpedienteService expedienteService;

    @GetMapping
    public ResponseEntity<List<ExpedienteDto>> getAllExpedientes() {
        return new ResponseEntity<>(expedienteService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpedienteSearchDto> getByIdExpediente(@PathVariable Long id) {
        return new ResponseEntity<>(expedienteService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ExpedienteDto> createExpediente(
            @Valid @RequestBody ExpedienteCreateDto dto,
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
                expedienteService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<ExpedienteDto> updateExpediente(
            @Valid @RequestBody ExpedienteUpdateDto dto,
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

        return new ResponseEntity<>(expedienteService.update(dto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpediente(@PathVariable Long id) {
        expedienteService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
