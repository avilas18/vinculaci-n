package com.ug.ec.controller.apis;

import com.ug.ec.dto.CitaMedicaDto;
import com.ug.ec.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas_medicas")
public class CitamedicaController {
    @Autowired
    private CitaMedicaService citaMedicaService;

    @GetMapping
    public ResponseEntity<List<CitaMedicaDto>> getAllCitamedica() {
        List<CitaMedicaDto> citas_medicas = citaMedicaService.getAll();
        return new ResponseEntity<>(citas_medicas, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaMedicaDto> getCatalogoById(@PathVariable Long id) {
        CitaMedicaDto citamedicas = citaMedicaService.getById(id);
        return new ResponseEntity<>(citamedicas, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CitaMedicaDto> createCitamedica(@RequestBody CitaMedicaDto citaMedicaDto) {
        CitaMedicaDto createdcitamedica = citaMedicaService.create(citaMedicaDto);
        return new ResponseEntity<>(createdcitamedica, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CitaMedicaDto> updateCitamedica(
            @PathVariable Long id,
            @RequestBody CitaMedicaDto citaMedicaDto
    ) {
        CitaMedicaDto updatedCitamedica = citaMedicaService.update(id, citaMedicaDto);
        return new ResponseEntity<>(updatedCitamedica, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCitamedica(@PathVariable Long id) {
        citaMedicaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}