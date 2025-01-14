package com.ug.ec.controller.apis;

import com.ug.ec.dto.AutoidentificacionEtnicaDto;
import com.ug.ec.service.AutoidentificacionEtnicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auto_id_etnica")
public class AutoIdEtnicaController {
    @Autowired
    private AutoidentificacionEtnicaService autoIDEtnicaService;

    @GetMapping
    public ResponseEntity<List<AutoidentificacionEtnicaDto>> getAllAutoIDEtnica() {
        return new ResponseEntity<>(
                autoIDEtnicaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<AutoidentificacionEtnicaDto> getByIdAutoIDEtnica(@PathVariable Long id) {
        return new ResponseEntity<>(
                autoIDEtnicaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<AutoidentificacionEtnicaDto> createAutoIDEtnica(@RequestBody AutoidentificacionEtnicaDto autoidentificacionEtnicaDto) {
        return new ResponseEntity<>(
                autoIDEtnicaService.create(autoidentificacionEtnicaDto),
                HttpStatus.OK
        );
    }

    @PutMapping
    public ResponseEntity<AutoidentificacionEtnicaDto> updateAutoIDEtnica(@RequestBody AutoidentificacionEtnicaDto autoidentificacionEtnicaDto) {
        return new ResponseEntity<>(
                autoIDEtnicaService.update(autoidentificacionEtnicaDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> deleteAutoIDEtnica(@PathVariable Long id) {
        autoIDEtnicaService.delete(id);
        return new ResponseEntity<>(
                "Registro eliminado",
                HttpStatus.OK
        );
    }

}
