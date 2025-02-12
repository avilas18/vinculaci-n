package com.ug.ec.controller.apis;

import com.ug.ec.dto.detalle_receta.DetalleRecetaCreateDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaSearchDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.DetalleRecetaService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-recetas")
public class DetalleRecetaController {
    @Autowired
    private DetalleRecetaService detalleRecetaService;

    @GetMapping
    public ResponseEntity<List<DetalleRecetaDto>> getAllDetalleRecetas() {
        return new ResponseEntity<>(
                detalleRecetaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleRecetaSearchDto> getByIdDetalleReceta(@PathVariable Long id) {
        return new ResponseEntity<>(
                detalleRecetaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<DetalleRecetaDto> createDetalleReceta(
            @Valid @RequestBody DetalleRecetaCreateDto dto,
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
                detalleRecetaService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<DetalleRecetaDto> updateDetalleReceta(
            @Valid @RequestBody DetalleRecetaUpdateDto dto,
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
                detalleRecetaService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetalleReceta(@PathVariable Long id) {
        detalleRecetaService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
