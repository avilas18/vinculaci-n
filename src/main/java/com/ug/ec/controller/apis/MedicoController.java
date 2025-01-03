package com.ug.ec.controller.apis;

import com.ug.ec.dto.medico.MedicoDto;
import com.ug.ec.dto.medico.MedicoSaveDto;
import com.ug.ec.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medico")
public class MedicoController {
    @Autowired
    private MedicoService medicoService;

    @GetMapping(value = "/users")
    public ResponseEntity<List<MedicoDto>> getAllMedicos() {
        return new ResponseEntity<>(
                medicoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/users/{id}")
    public ResponseEntity<MedicoDto> getByIdMedico(@PathVariable Long id) {
        return new ResponseEntity<>(
                medicoService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping(value = "/users")
    public ResponseEntity<MedicoDto> createMedico(@RequestBody MedicoSaveDto medicoSaveDto) {
        return new ResponseEntity<>(
                medicoService.create(medicoSaveDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping(value = "/users")
    public ResponseEntity<MedicoDto> updateMedico(@RequestBody MedicoSaveDto medicoSaveDto) {
        return new ResponseEntity<>(
                medicoService.update(medicoSaveDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/users/{id}")
    public ResponseEntity<String> deleteMedico(@PathVariable Long id) {
        medicoService.delete(id);

        return new ResponseEntity<>(
                "Registro eliminado",
                HttpStatus.OK
        );
    }
}
