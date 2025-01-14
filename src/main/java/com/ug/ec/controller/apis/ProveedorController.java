package com.ug.ec.controller.apis;

import com.ug.ec.dto.ProveedorDto;
import com.ug.ec.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @GetMapping(value = "/{id}")
    public ResponseEntity<ProveedorDto> getProveedorById(@PathVariable Long id) {
        return new ResponseEntity<ProveedorDto>(
                proveedorService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<ProveedorDto> createProveedor(@RequestBody ProveedorDto proveedorDto) {
        return new ResponseEntity<ProveedorDto>(
                proveedorService.create(proveedorDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping(value = "{id}")
    public ResponseEntity<ProveedorDto> updateProveedor(
            @PathVariable Long id, @RequestBody ProveedorDto proveedorDto) {

        return new ResponseEntity<ProveedorDto>(
                proveedorService.update(id, proveedorDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteProveedor(@PathVariable Long id) {
        proveedorService.delete(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
}
