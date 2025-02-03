package com.ug.ec.controller.apis;

import com.ug.ec.dto.ProvinciaDto;
import com.ug.ec.service.ProvinciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/provincias")
public class ProvinciaController {
    @Autowired
    private ProvinciaService provinciaService;

    @GetMapping
    public ResponseEntity<List<ProvinciaDto>> getAllProvincias() {
        List<ProvinciaDto> provincias = provinciaService.getAll();
        return new ResponseEntity<>(provincias, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProvinciaDto> getProvinciaById(@PathVariable Long id) {
        ProvinciaDto provincia = provinciaService.getById(id);
        return new ResponseEntity<>(provincia, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ProvinciaDto> createProvincia(@RequestBody ProvinciaDto provinciaDto) {
        ProvinciaDto createdProvincia = provinciaService.create(provinciaDto);
        return new ResponseEntity<>(createdProvincia, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProvinciaDto> updateProvincia(
            @PathVariable Long id,
            @RequestBody ProvinciaDto provinciaDto
    ) {
        ProvinciaDto updatedProvincia = provinciaService.update(id, provinciaDto);
        return new ResponseEntity<>(updatedProvincia, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProvincia(@PathVariable Long id) {
        provinciaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
