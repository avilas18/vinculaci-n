package com.ug.ec.controller.apis;

import com.ug.ec.dto.PuebloDto;
import com.ug.ec.service.PuebloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pueblos")
public class PuebloController {
    @Autowired
    private PuebloService puebloService;

    @GetMapping
    public ResponseEntity<List<PuebloDto>> getAllPueblos() {
        List<PuebloDto> pueblos = puebloService.getAll();
        return new ResponseEntity<>(pueblos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PuebloDto> getPuebloById(@PathVariable Long id) {
        PuebloDto pueblo = puebloService.getById(id);
        if (pueblo != null) {
            return new ResponseEntity<>(pueblo, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<PuebloDto> createPueblo(@RequestBody PuebloDto puebloDto) {
        PuebloDto createdPueblo = puebloService.create(puebloDto);
        return new ResponseEntity<>(createdPueblo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PuebloDto> updatePueblo(
            @PathVariable Long id,
            @RequestBody PuebloDto puebloDto) {
        PuebloDto updatedPueblo = puebloService.update(id, puebloDto);
        if (updatedPueblo != null) {
            return new ResponseEntity<>(updatedPueblo, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePueblo(@PathVariable Long id) {
        puebloService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
