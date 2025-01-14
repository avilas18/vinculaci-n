package com.ug.ec.controller.apis;

import com.ug.ec.dto.EstablecimientoDto;
import com.ug.ec.service.EstablecimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/establecimientos")
public class EstablecimientoController {

    @Autowired
    private EstablecimientoService establecimientoService;

    @GetMapping
    public ResponseEntity<List<EstablecimientoDto>> getAll() {
        List<EstablecimientoDto> establecimientos = establecimientoService.getAll();
        return new ResponseEntity<>(establecimientos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstablecimientoDto> getById(@PathVariable Long id) {
        EstablecimientoDto establecimiento = establecimientoService.getById(id);
        if (establecimiento != null) {
            return new ResponseEntity<>(establecimiento, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<EstablecimientoDto> create(@RequestBody EstablecimientoDto establecimientoDto) {
        EstablecimientoDto newEstablecimiento = establecimientoService.create(establecimientoDto);
        return new ResponseEntity<>(newEstablecimiento, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstablecimientoDto> update(@PathVariable Long id, @RequestBody EstablecimientoDto establecimientoDto) {
        EstablecimientoDto updatedEstablecimiento = establecimientoService.update(id, establecimientoDto);
        if (updatedEstablecimiento != null) {
            return new ResponseEntity<>(updatedEstablecimiento, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        establecimientoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
