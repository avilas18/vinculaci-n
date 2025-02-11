package com.ug.ec.controller.apis;

import com.ug.ec.dto.permiso.PermisoDto;
import com.ug.ec.dto.permiso.PermisoNameDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.PermisoService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/permisos")
public class PermisoController {
    @Autowired
    private PermisoService permisoService;

    @GetMapping
    public ResponseEntity<List<PermisoDto>> getAllPermisos() {
        return new ResponseEntity<>(
                permisoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PermisoNameDto> getByIdPermiso(@PathVariable Long id) {
        return new ResponseEntity<>(
                permisoService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<PermisoDto> createPermiso(
            @Valid @RequestBody PermisoDto dto,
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
                permisoService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<PermisoDto> updatePermiso(
            @Valid @RequestBody PermisoDto dto,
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
                permisoService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePermiso(@PathVariable Long id) {
        permisoService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
