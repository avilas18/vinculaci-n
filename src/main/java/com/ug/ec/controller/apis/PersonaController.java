package com.ug.ec.controller.apis;

import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.dto.persona.PersonaSearchDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.PersonaService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {
    @Autowired
    private PersonaService personaService;

    @GetMapping
    public ResponseEntity<List<PersonaDto>> getAllPersonas() {
        return new ResponseEntity<List<PersonaDto>>(
                personaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    private ResponseEntity<PersonaSearchDto> getByIdPersona(@PathVariable Long id) {
        return new ResponseEntity<>(
                personaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<PersonaDto> createPersona(
            @Valid @RequestBody PersonaDto dto,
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
                personaService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    private ResponseEntity<PersonaDto> updatePersona(
            @Valid @RequestBody PersonaDto dto, BindingResult result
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
                personaService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<String> updatePersona(@PathVariable Long id) {
        personaService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
