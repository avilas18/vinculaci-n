package com.ug.ec.controller.apis;

import com.ug.ec.dto.MedicamentoDto;
import com.ug.ec.service.MedicamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoController {

    @Autowired
    private MedicamentoService medicamentoService;

    @GetMapping
    public ResponseEntity<List<MedicamentoDto>> getAll() {
        List<MedicamentoDto> medicamentos = medicamentoService.getAll();
        return new ResponseEntity<>(medicamentos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicamentoDto> getById(@PathVariable Long id) {
        MedicamentoDto medicamentoDto = medicamentoService.getById(id);
        if (medicamentoDto != null) {
            return new ResponseEntity<>(medicamentoDto, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<MedicamentoDto> create(@RequestBody MedicamentoDto medicamentoDto) {
        MedicamentoDto created = medicamentoService.create(medicamentoDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicamentoDto> update(@PathVariable Long id, @RequestBody MedicamentoDto medicamentoDto) {
        MedicamentoDto updated = medicamentoService.update(id, medicamentoDto);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        medicamentoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
