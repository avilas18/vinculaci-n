package com.ug.ec.controller.apis;

import com.ug.ec.dto.ExpedienteDto;
import com.ug.ec.service.ExpedienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expedientes")
public class ExpedienteController {

    @Autowired
    private ExpedienteService expedienteService;

    @GetMapping
    public ResponseEntity<List<ExpedienteDto>> getAll() {
        List<ExpedienteDto> expedientes = expedienteService.getAll();
        return new ResponseEntity<>(expedientes, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpedienteDto> getById(@PathVariable Long id) {
        ExpedienteDto expedienteDto = expedienteService.getById(id);
        if (expedienteDto != null) {
            return new ResponseEntity<>(expedienteDto, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<ExpedienteDto> create(@RequestBody ExpedienteDto expedienteDto) {
        ExpedienteDto created = expedienteService.create(expedienteDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpedienteDto> update(@PathVariable Long id, @RequestBody ExpedienteDto expedienteDto) {
        ExpedienteDto updated = expedienteService.update(id, expedienteDto);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        expedienteService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
