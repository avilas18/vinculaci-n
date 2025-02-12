package com.ug.ec.controller.apis;

import com.ug.ec.dto.cita_medica.CitaMedicaDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.CitaMedicaService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas-medicas")
public class CitaMedicaController {
    @Autowired
    private CitaMedicaService citaMedicaService;

    @GetMapping
    public ResponseEntity<List<CitaMedicaDto>> getAllCitasMedicas() {
        return new ResponseEntity<>(
                citaMedicaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaMedicaDto> getByIdCitaMedica(@PathVariable Long id) {
        return new ResponseEntity<>(
                citaMedicaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<CitaMedicaDto> createCitaMedica(
            @Valid @RequestBody CitaMedicaDto dto,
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
                citaMedicaService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<CitaMedicaDto> updateCitaMedica(
            @Valid @RequestBody CitaMedicaDto dto,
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
                citaMedicaService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCitaMedica(@PathVariable Long id) {
        citaMedicaService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
