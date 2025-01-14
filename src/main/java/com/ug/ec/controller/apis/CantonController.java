package com.ug.ec.controller.apis;

import com.ug.ec.dto.CantonDto;
import com.ug.ec.service.CantonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canton")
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
    public ResponseEntity<CantonDto> createCanton(@RequestBody CantonDto cantonDto) {
        return new ResponseEntity<>(
                cantonService.create(cantonDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<CantonDto> updateCanton(@RequestBody CantonDto cantonDto) {
        return new ResponseEntity<>(
                cantonService.update(cantonDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> deleteCanton(@PathVariable Long id) {
        cantonService.delete(id);
        return new ResponseEntity<>(
                "Registro eliminado",
                HttpStatus.OK
        );
    }

}
