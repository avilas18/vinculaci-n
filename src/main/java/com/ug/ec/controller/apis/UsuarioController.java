package com.ug.ec.controller.apis;

import com.ug.ec.dto.usuario.UsuarioDto;
import com.ug.ec.dto.usuario.UsuarioCreateDto;
import com.ug.ec.dto.usuario.UsuarioUpdateDto;
import com.ug.ec.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping(value = "/users")
    private ResponseEntity<List<UsuarioDto>> getAllUsuarios() {
        return new ResponseEntity<List<UsuarioDto>>(
                usuarioService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/users/{id}")
    private ResponseEntity<UsuarioDto> getByIdUsuario(@PathVariable Long id) {
        return new ResponseEntity<>(
                usuarioService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping(value = "/users")
    private ResponseEntity<UsuarioDto> createUsuario(@RequestBody UsuarioCreateDto usuarioCreateDto) {
        return new ResponseEntity<>(
                usuarioService.create(usuarioCreateDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping(value = "/users")
    private ResponseEntity<UsuarioDto> updateUsuario(@RequestBody UsuarioUpdateDto usuarioCreateDto) {
        return new ResponseEntity<>(
                usuarioService.update(usuarioCreateDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/users/{id}")
    private ResponseEntity<String> deleteUsuario(@PathVariable Long id) {
        return new ResponseEntity<>(
                "Registro eliminado",
                HttpStatus.OK
        );
    }
}
