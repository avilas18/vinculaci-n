package com.ug.ec.controller.apis;

import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.dto.provincia.ProvinciaNameDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.ProvinciaService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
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
    public ResponseEntity<ProvinciaNameDto> getByIdProvincia(@PathVariable Long id) {

        return new ResponseEntity<>(provinciaService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ProvinciaDto> createProvincia(
            @Valid @RequestBody ProvinciaDto provinciaDto,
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

        ProvinciaDto createdProvincia = provinciaService.create(provinciaDto);
        return new ResponseEntity<>(createdProvincia, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<ProvinciaDto> updateProvincia(
            @Valid @RequestBody ProvinciaDto provinciaDto,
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

        ProvinciaDto updatedProvincia = provinciaService.update(provinciaDto);
        return new ResponseEntity<>(updatedProvincia, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProvincia(@PathVariable Long id) {
        provinciaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
