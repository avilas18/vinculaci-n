package com.ug.ec.controller.apis;

import com.ug.ec.dto.canton.CantonCreateDto;
import com.ug.ec.dto.canton.CantonDto;
import com.ug.ec.dto.canton.CantonUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.CantonService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cantones")
public class CantonController {
    @Autowired
    private CantonService cantonService;

    @GetMapping
    public ResponseEntity<List<CantonDto>> getAllCantones() {
        return new ResponseEntity<>(
                cantonService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<CantonDto> getByIdCanton(@PathVariable Long id) {
        return new ResponseEntity<>(
                cantonService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<CantonDto> createCanton(
            @Valid @RequestBody CantonCreateDto dto,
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
                cantonService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<CantonDto> updateCanton(
            @Valid @RequestBody CantonUpdateDto dto,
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
                cantonService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteCanton(@PathVariable Long id) {
        cantonService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
