package com.ug.ec.controller.apis;

import com.ug.ec.dto.proveedor.ProveedorDto;
import com.ug.ec.dto.proveedor.ProveedorNameDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.ProveedorService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    @Autowired
    private ProveedorService proveedorService;

    @GetMapping
    public ResponseEntity<List<ProveedorDto>> getAllProveedores() {
        return new ResponseEntity<List<ProveedorDto>>(
                proveedorService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorNameDto> getProveedorById(@PathVariable Long id) {
        return new ResponseEntity<>(
                proveedorService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<ProveedorDto> createProveedor(
            @Valid @RequestBody ProveedorDto dto,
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
                proveedorService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<ProveedorDto> updateProveedor(
            @Valid @RequestBody ProveedorDto dto,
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
                proveedorService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProveedor(@PathVariable Long id) {
        proveedorService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
