package com.ug.ec.controller.apis;

import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaCreateDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaSearchDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.AutoidentificacionEtnicaService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auto-identidad-etnicas")
public class AutoIdEtnicaController {
    @Autowired
    private AutoidentificacionEtnicaService autoIDEtnicaService;

    @GetMapping
    public ResponseEntity<List<IdentidadEtnicaDto>> getAllAutoIDEtnica() {
        return new ResponseEntity<>(
                autoIDEtnicaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<IdentidadEtnicaSearchDto> getByIdAutoIDEtnica(@PathVariable Long id) {
        return new ResponseEntity<>(
                autoIDEtnicaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<IdentidadEtnicaDto> createAutoIDEtnica(
            @Valid @RequestBody IdentidadEtnicaCreateDto dto,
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
                autoIDEtnicaService.create(dto),
                HttpStatus.OK
        );
    }

    @PutMapping
    public ResponseEntity<IdentidadEtnicaDto> updateAutoIDEtnica(
            @Valid @RequestBody IdentidadEtnicaUpdateDto dto,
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
                autoIDEtnicaService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteAutoIDEtnica(@PathVariable Long id) {
        autoIDEtnicaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
