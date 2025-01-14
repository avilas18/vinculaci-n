package com.ug.ec.controller.apis;

import com.ug.ec.dto.ExpedienteDiagnosticoDto;
import com.ug.ec.service.ExpedienteDiagnosticoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expediente-diagnostico")
public class ExpedienteDiagnosticoController {
    @Autowired
    private ExpedienteDiagnosticoService expedienteDiagnosticoService;

    @GetMapping
    public ResponseEntity<List<ExpedienteDiagnosticoDto>> getAll() {
        return new ResponseEntity<>(
                expedienteDiagnosticoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpedienteDiagnosticoDto> getById(@PathVariable Long id) {
        ExpedienteDiagnosticoDto dto = expedienteDiagnosticoService.getById(id);
        return dto != null
                ? new ResponseEntity<>(dto, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<ExpedienteDiagnosticoDto> create(@RequestBody ExpedienteDiagnosticoDto expedienteDiagnosticoDto) {
        return new ResponseEntity<>(
                expedienteDiagnosticoService.create(expedienteDiagnosticoDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpedienteDiagnosticoDto> update(
            @PathVariable Long id,
            @RequestBody ExpedienteDiagnosticoDto expedienteDiagnosticoDto) {
        ExpedienteDiagnosticoDto updated = expedienteDiagnosticoService.update(id, expedienteDiagnosticoDto);
        return updated != null
                ? new ResponseEntity<>(updated, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        expedienteDiagnosticoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
