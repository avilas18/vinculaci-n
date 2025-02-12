package com.ug.ec.controller.apis;

import com.ug.ec.dto.catalogo.CatalogoDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.CatalogoService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalogos")
public class CatalogoController {
    @Autowired
    private CatalogoService catalogoService;

    @GetMapping
    public ResponseEntity<List<CatalogoDto>> getAllCatalogos() {
        return new ResponseEntity<>(
                catalogoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<CatalogoDto> getbyIdCatalog(@PathVariable Long id) {
        return new ResponseEntity<>(
                catalogoService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<CatalogoDto> createCatalogo(
            @Valid @RequestBody CatalogoDto dto,
            BindingResult result
    ) throws CustomException {

        if(result.hasFieldErrors()) {
            throw new CustomException(
                    "Error de campos",
                    ValidationBindingResult.getValidationErrors(result),
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        return new ResponseEntity<>(
                catalogoService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<CatalogoDto> updateCatalogo(
            @Valid @RequestBody CatalogoDto dto,
            BindingResult result
    ) throws CustomException {

        if(result.hasFieldErrors()) {
            throw new CustomException(
                    "Error de campos",
                    ValidationBindingResult.getValidationErrors(result),
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        return new ResponseEntity<>(
                catalogoService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteCatalogo(@PathVariable Long id) {
        catalogoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
