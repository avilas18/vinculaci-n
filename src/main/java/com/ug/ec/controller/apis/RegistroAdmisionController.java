package com.ug.ec.controller.apis;

import com.ug.ec.dto.RegistroAdmisionDto;
import com.ug.ec.service.RegistroAdmisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registros-admision")
public class RegistroAdmisionController {
    @Autowired
    private RegistroAdmisionService registroAdmisionService;

    @GetMapping
    public ResponseEntity<List<RegistroAdmisionDto>> getAllRegistros() {
        List<RegistroAdmisionDto> registros = registroAdmisionService.getAll();
        return new ResponseEntity<>(registros, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistroAdmisionDto> getRegistroById(@PathVariable Long id) {
        RegistroAdmisionDto registro = registroAdmisionService.getById(id);
        if (registro != null) {
            return new ResponseEntity<>(registro, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<RegistroAdmisionDto> createRegistro(@RequestBody RegistroAdmisionDto registroDto) {
        RegistroAdmisionDto createdRegistro = registroAdmisionService.create(registroDto);
        return new ResponseEntity<>(createdRegistro, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegistroAdmisionDto> updateRegistro(
            @PathVariable Long id,
            @RequestBody RegistroAdmisionDto registroDto) {
        RegistroAdmisionDto updatedRegistro = registroAdmisionService.update(id, registroDto);
        if (updatedRegistro != null) {
            return new ResponseEntity<>(updatedRegistro, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegistro(@PathVariable Long id) {
        registroAdmisionService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
