package com.ug.ec.controller.apis;

import com.ug.ec.dto.ParroquiaDto;
import com.ug.ec.service.ParroquiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @GetMapping(value = "/{id}")
    public ResponseEntity<ParroquiaDto> getParroquiaById(@PathVariable Long id) {
        return new ResponseEntity<ParroquiaDto>(
                parroquiaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<ParroquiaDto> createParroquia(@RequestBody ParroquiaDto parroquiaDto) {
        return new ResponseEntity<ParroquiaDto>(
                parroquiaService.create(parroquiaDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ParroquiaDto> updateParroquia(
            @PathVariable Long id, @RequestBody ParroquiaDto parroquiaDto) {

        return new ResponseEntity<ParroquiaDto>(
                parroquiaService.update(id, parroquiaDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteParroquia(@PathVariable Long id) {
        parroquiaService.delete(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
}
