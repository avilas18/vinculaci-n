package com.ug.ec.controller.apis;

import com.ug.ec.dto.EmpleadoDto;
import com.ug.ec.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleado")
public class EmpleadoController {
    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping(value = "/users")
    private ResponseEntity<List<EmpleadoDto>> getAllEmpleados() {
        return new ResponseEntity<List<EmpleadoDto>>(
                empleadoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/users/{id}")
    private ResponseEntity<EmpleadoDto> getByIdEmpleado(@PathVariable Long id) {
        return new ResponseEntity<>(
                empleadoService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping(value = "/users")
    private ResponseEntity<EmpleadoDto> createEmpleado(@RequestBody EmpleadoDto empleadoDto) {
        return new ResponseEntity<EmpleadoDto>(
                empleadoService.create(empleadoDto),
                HttpStatus.CREATED
        );
    }
}
