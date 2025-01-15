package com.ug.ec.controller.apis;

import com.ug.ec.dto.AgendamientoCitaDto;
import com.ug.ec.service.AgendamientoCitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/agendamiento")
public class AgendamientoCitaController {
    @Autowired
    private AgendamientoCitaService agendamientoCitaService;

    @GetMapping(value = "/citas")
    public ResponseEntity<List<AgendamientoCitaDto>> getAllAgendaCitas() {
        return new ResponseEntity<List<AgendamientoCitaDto>>(
                agendamientoCitaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/users/{id}")
    private ResponseEntity<AgendamientoCitaDto> getByIdAgendaCita(@PathVariable Long id) {
        return new ResponseEntity<>(
                agendamientoCitaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping(value = "/citas")
    public ResponseEntity<AgendamientoCitaDto> createAgendaCitas(@RequestBody AgendamientoCitaDto agendamientoCitaDto) {
        return new ResponseEntity<AgendamientoCitaDto>(
                agendamientoCitaService.create(agendamientoCitaDto),
                HttpStatus.CREATED
        );
    }
}
