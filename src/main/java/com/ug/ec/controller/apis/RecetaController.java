package com.ug.ec.controller.apis;

import com.ug.ec.dto.RecetaDto;
import com.ug.ec.service.RecetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recetas")
public class RecetaController {
    @Autowired
    private RecetaService recetaService;

    @GetMapping
    public ResponseEntity<List<RecetaDto>> getAllRecetas() {
        List<RecetaDto> recetas = recetaService.getAll();
        return new ResponseEntity<>(recetas, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecetaDto> getRecetaById(@PathVariable Long id) {
        RecetaDto receta = recetaService.getById(id);
        if (receta != null) {
            return new ResponseEntity<>(receta, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<RecetaDto> createReceta(@RequestBody RecetaDto recetaDto) {
        RecetaDto createdReceta = recetaService.create(recetaDto);
        return new ResponseEntity<>(createdReceta, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecetaDto> updateReceta(
            @PathVariable Long id,
            @RequestBody RecetaDto recetaDto) {
        RecetaDto updatedReceta = recetaService.update(id, recetaDto);
        if (updatedReceta != null) {
            return new ResponseEntity<>(updatedReceta, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReceta(@PathVariable Long id) {
        recetaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
