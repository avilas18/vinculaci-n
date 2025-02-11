package com.ug.ec.controller.apis;

import com.ug.ec.dto.medico.MedicoCreateDto;
import com.ug.ec.dto.medico.MedicoDto;
import com.ug.ec.dto.medico.MedicoSearchDto;
import com.ug.ec.dto.medico.MedicoUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.MedicoService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {
    @Autowired
    private MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<MedicoDto>> getAllMedicos() {
        return new ResponseEntity<>(
                medicoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicoSearchDto> getByIdMedico(@PathVariable Long id) {
        return new ResponseEntity<>(
                medicoService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<MedicoDto> createMedico(
            @Valid @RequestBody MedicoCreateDto dto,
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
                medicoService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<MedicoDto> updateMedico(
            @Valid @RequestBody MedicoUpdateDto dto,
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
                medicoService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteMedico(@PathVariable Long id) {
        medicoService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
