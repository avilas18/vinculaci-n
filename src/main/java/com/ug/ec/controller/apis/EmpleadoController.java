package com.ug.ec.controller.apis;

import com.ug.ec.dto.empleado.EmpleadoCreateDto;
import com.ug.ec.dto.empleado.EmpleadoDto;
import com.ug.ec.dto.empleado.EmpleadoSearchDto;
import com.ug.ec.dto.empleado.EmpleadoUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.EmpleadoService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping
    public ResponseEntity<List<EmpleadoDto>> getAllEmpleados() {
        return new ResponseEntity<List<EmpleadoDto>>(
                empleadoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoSearchDto> getByIdEmpleado(@PathVariable Long id) {
        return new ResponseEntity<>(
                empleadoService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<EmpleadoDto> createEmpleado(
            @Valid @RequestBody EmpleadoCreateDto dto,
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
                empleadoService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<EmpleadoDto> updateEmpleado(
            @Valid @RequestBody EmpleadoUpdateDto dto,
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
                empleadoService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmpleado(@PathVariable Long id) {
        empleadoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
