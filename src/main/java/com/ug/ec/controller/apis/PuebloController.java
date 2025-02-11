package com.ug.ec.controller.apis;

import com.ug.ec.dto.pueblo.PuebloDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.PuebloService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.naming.Binding;
import java.util.List;

@RestController
@RequestMapping("/api/pueblos")
public class PuebloController {
    @Autowired
    private PuebloService puebloService;

    @GetMapping
    public ResponseEntity<List<PuebloDto>> getAllPueblos() {
        List<PuebloDto> pueblos = puebloService.getAll();
        return new ResponseEntity<>(pueblos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PuebloDto> getByIdPueblo(@PathVariable Long id) {

        return new ResponseEntity<>(puebloService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PuebloDto> createPueblo(
            @Valid @RequestBody PuebloDto dto,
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

        return new ResponseEntity<>(puebloService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<PuebloDto> updatePueblo(
            @Valid @RequestBody PuebloDto dto,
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

        return new ResponseEntity<>(puebloService.update(dto), HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePueblo(@PathVariable Long id) {
        puebloService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
