package com.ug.ec.controller.apis;

import com.ug.ec.dto.barrio.BarrioCreateDto;
import com.ug.ec.dto.barrio.BarrioDto;
import com.ug.ec.dto.barrio.BarrioUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.BarrioService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barrios")
public class BarrioController {
    @Autowired
    private BarrioService barrioService;

    @GetMapping
    public ResponseEntity<List<BarrioDto>> getAllBarrios() {
        return new ResponseEntity<>(
                barrioService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<BarrioDto> getByIdBarrio(@PathVariable Long id) {
        return new ResponseEntity<>(
                barrioService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<BarrioDto> createBarrio(
            @Valid @RequestBody BarrioCreateDto dto,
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
                barrioService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<BarrioDto> updateBarrio(
            @Valid @RequestBody BarrioUpdateDto dto,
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
                barrioService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteBarrio(@PathVariable Long id) {
        barrioService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
