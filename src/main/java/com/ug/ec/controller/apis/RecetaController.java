package com.ug.ec.controller.apis;

import com.ug.ec.dto.receta.RecetaCreateDto;
import com.ug.ec.dto.receta.RecetaDto;
import com.ug.ec.dto.receta.RecetaSearchDto;
import com.ug.ec.dto.receta.RecetaUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.RecetaService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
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
    public ResponseEntity<RecetaSearchDto> getRecetaById(@PathVariable Long id) {
        return new ResponseEntity<>(recetaService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<RecetaDto> createReceta(
            @Valid @RequestBody RecetaCreateDto dto, BindingResult result
    ) throws CustomException {

        if(result.hasFieldErrors()) {
            throw new CustomException(
                    "Error de campos",
                    ValidationBindingResult.getValidationErrors(result),
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        return new ResponseEntity<>(recetaService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<RecetaDto> updateReceta(
            @Valid @RequestBody RecetaUpdateDto dto, BindingResult result
    ) throws CustomException {

        if(result.hasFieldErrors()) {
            throw new CustomException(
                    "Error de campos",
                    ValidationBindingResult.getValidationErrors(result),
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        return new ResponseEntity<>(recetaService.update(dto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReceta(@PathVariable Long id) {
        recetaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
