package com.ug.ec.controller.apis;

import com.ug.ec.dto.BarrioDto;
import com.ug.ec.service.BarrioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barrio")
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
    public ResponseEntity<BarrioDto> createBarrio(@RequestBody BarrioDto barrioDto) {
        return new ResponseEntity<>(
                barrioService.create(barrioDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<BarrioDto> updateBarrio(@RequestBody BarrioDto barrioDto) {
        return new ResponseEntity<>(
                barrioService.update(barrioDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> deleteBarrio(@PathVariable Long id) {
        barrioService.delete(id);
        return new ResponseEntity<>(
                "Registro eliminado",
                HttpStatus.OK
        );
    }

}
