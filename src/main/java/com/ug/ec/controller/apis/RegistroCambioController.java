package com.ug.ec.controller.apis;

import com.ug.ec.dto.RegistroCambioDto;
import com.ug.ec.service.RegistroCambioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registros-cambio")
public class RegistroCambioController {
    @Autowired
    private RegistroCambioService registroCambioService;

    @GetMapping
    public ResponseEntity<List<RegistroCambioDto>> getAllRegistrosCambio() {
        List<RegistroCambioDto> registros = registroCambioService.getAll();
        return new ResponseEntity<>(registros, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistroCambioDto> getRegistroCambioById(@PathVariable Long id) {
        RegistroCambioDto registro = registroCambioService.getById(id);
        if (registro != null) {
            return new ResponseEntity<>(registro, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<RegistroCambioDto> createRegistroCambio(@RequestBody RegistroCambioDto registroCambioDto) {
        RegistroCambioDto createdRegistro = registroCambioService.create(registroCambioDto);
        return new ResponseEntity<>(createdRegistro, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegistroCambioDto> updateRegistroCambio(
            @PathVariable Long id,
            @RequestBody RegistroCambioDto registroCambioDto) {
        RegistroCambioDto updatedRegistro = registroCambioService.update(id, registroCambioDto);
        if (updatedRegistro != null) {
            return new ResponseEntity<>(updatedRegistro, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegistroCambio(@PathVariable Long id) {
        registroCambioService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
