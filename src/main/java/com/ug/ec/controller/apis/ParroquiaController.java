package com.ug.ec.controller.apis;

import com.ug.ec.dto.parroquia.ParroquiaCreateDto;
import com.ug.ec.dto.parroquia.ParroquiaDto;
import com.ug.ec.dto.parroquia.ParroquiaSearchDto;
import com.ug.ec.dto.parroquia.ParroquiaUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.ParroquiaService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parroquias")
public class ParroquiaController {

    @Autowired
    private ParroquiaService parroquiaService;

    @GetMapping
    public ResponseEntity<List<ParroquiaDto>> getAllParroquias() {
        return new ResponseEntity<List<ParroquiaDto>>(
                parroquiaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParroquiaSearchDto> getParroquiaById(@PathVariable Long id) {
        return new ResponseEntity<>(
                parroquiaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<ParroquiaDto> createParroquia(
            @Valid @RequestBody ParroquiaCreateDto dto,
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
                parroquiaService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<ParroquiaDto> updateParroquia(
            @Valid @RequestBody ParroquiaUpdateDto dto,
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
                parroquiaService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParroquia(@PathVariable Long id) {
        parroquiaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
