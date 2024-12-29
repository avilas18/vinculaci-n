package com.ug.ec.controller.apis;

import com.ug.ec.dto.PersonaDto;
import com.ug.ec.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persona")
public class PersonaController {
    @Autowired
    private PersonaService personaService;

    @GetMapping(value = "/users")
    private ResponseEntity<List<PersonaDto>> getAllPersonas() {
        return new ResponseEntity<List<PersonaDto>>(
                personaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/users/{id}")
    private ResponseEntity<PersonaDto> getByIdPersona(@PathVariable Long id) {
        return new ResponseEntity<>(
                personaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping(value = "/users")
    private ResponseEntity<PersonaDto> createPersona(@RequestBody PersonaDto personaDto) {
        return new ResponseEntity<PersonaDto>(
                personaService.create(personaDto),
                HttpStatus.CREATED
        );
    }
}
