package com.ug.ec.controller.apis;

import com.ug.ec.dto.RolDto;
import com.ug.ec.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolController {

    @Autowired
    private RolService rolService;

    @GetMapping
    public ResponseEntity<List<RolDto>> getAllRoles() {
        return new ResponseEntity<List<RolDto>>(
                rolService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<RolDto> getRolById(@PathVariable Long id) {
        return new ResponseEntity<RolDto>(
                rolService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<RolDto> createRol(@RequestBody RolDto rolDto) {
        return new ResponseEntity<RolDto>(
                rolService.create(rolDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping(value = "{id}")
    public ResponseEntity<RolDto> updateRol(
            @PathVariable Long id, @RequestBody RolDto rolDto) {

        return new ResponseEntity<RolDto>(
                rolService.update(id, rolDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteRol(@PathVariable Long id) {
        rolService.delete(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
}
