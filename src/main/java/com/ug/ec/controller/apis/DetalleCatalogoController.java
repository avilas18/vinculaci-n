package com.ug.ec.controller.apis;

import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoCreateDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoSearchDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.DetalleCatalogoService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-catalogos")
public class DetalleCatalogoController {
    @Autowired
    private DetalleCatalogoService detalleCatalogoService;

    @GetMapping
    public ResponseEntity<List<DetalleCatalogoDto>> getAllDetalleCatalogos() {
        return new ResponseEntity<>(
                detalleCatalogoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleCatalogoSearchDto> getByIdDetalleCatalogo(@PathVariable Long id) {
        return new ResponseEntity<>(
                detalleCatalogoService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<DetalleCatalogoDto> createDetalleCatalogo(
            @Valid @RequestBody DetalleCatalogoCreateDto dto,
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
                detalleCatalogoService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<DetalleCatalogoDto> updateDetalleCatalogo(
            @Valid @RequestBody DetalleCatalogoUpdateDto dto,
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
                detalleCatalogoService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetaleCatalogo(@PathVariable Long id) {
        detalleCatalogoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
