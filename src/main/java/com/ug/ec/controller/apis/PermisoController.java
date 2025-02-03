package com.ug.ec.controller.apis;

import com.ug.ec.dto.PermisoDto;
import com.ug.ec.service.PermisoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<PermisoDto> getByIdPermiso(@PathVariable Long id) {
        return new ResponseEntity<>(
                permisoService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<PermisoDto> createPermiso(@RequestBody PermisoDto permisoDto) {
        return new ResponseEntity<>(
                permisoService.create(permisoDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<PermisoDto> updatePermiso(@RequestBody PermisoDto permisoDto) {
        return new ResponseEntity<>(
                permisoService.update(permisoDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePermiso(@PathVariable Long id) {
        permisoService.delete(id);

        return new ResponseEntity<>(
                "Registro Eliminado",
                HttpStatus.OK
        );
    }
}
