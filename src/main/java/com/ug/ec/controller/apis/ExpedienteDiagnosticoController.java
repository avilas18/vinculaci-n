package com.ug.ec.controller.apis;

import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoCreateDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoSearchDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.ExpedienteDiagnosticoService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expediente-diagnosticos")
public class ExpedienteDiagnosticoController {
    @Autowired
    private ExpedienteDiagnosticoService expedienteDiagnosticoService;

    @GetMapping
    public ResponseEntity<List<ExpedienteDiagnosticoDto>> getAllExpedienteDiagnosticos() {
        return new ResponseEntity<>(
                expedienteDiagnosticoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpedienteDiagnosticoSearchDto> getByIdExpedienteDiagnostico(
            @PathVariable Long id
    ) {

        return new ResponseEntity<>(expedienteDiagnosticoService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ExpedienteDiagnosticoDto> createExpedienteDiagnostico(
            @Valid @RequestBody ExpedienteDiagnosticoCreateDto dto,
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
                expedienteDiagnosticoService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<ExpedienteDiagnosticoDto> updateExpedienteDiagnostico(
            @Valid @RequestBody ExpedienteDiagnosticoUpdateDto dto,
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
                expedienteDiagnosticoService.update(dto),
                HttpStatus.OK
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpedienteDiagnostico(@PathVariable Long id) {
        expedienteDiagnosticoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
