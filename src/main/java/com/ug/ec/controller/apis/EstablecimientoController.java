package com.ug.ec.controller.apis;

import com.ug.ec.dto.establecimiento.EstablecimientoDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.EstablecimientoService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/establecimientos")
public class EstablecimientoController {

    @Autowired
    private EstablecimientoService establecimientoService;

    @GetMapping
    public ResponseEntity<List<EstablecimientoDto>> getAllEstablecimientos() {

        return new ResponseEntity<>(establecimientoService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstablecimientoDto> getByIdEstablecimiento(@PathVariable Long id) {

        return new ResponseEntity<>(establecimientoService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<EstablecimientoDto> createEstablecimiento(
            @Valid @RequestBody EstablecimientoDto dto,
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
                establecimientoService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<EstablecimientoDto> updateEstablecimiento(
            @Valid @RequestBody EstablecimientoDto establecimientoDto,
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
                establecimientoService.update(establecimientoDto),
                HttpStatus.OK
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstablecimiento(@PathVariable Long id) {
        establecimientoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
