package com.ug.ec.controller.apis;

import com.ug.ec.dto.CitaMedicaDto;
import com.ug.ec.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citamedica")
public class CitamedicaController {

    @Autowired
    private CitaMedicaService citaMedicaService;

    @GetMapping
    public ResponseEntity<List<CitaMedicaDto>> getAllcitamedica() {
        return new ResponseEntity<List<CitaMedicaDto>>(
                citaMedicaService.getAll(),
                HttpStatus.OK
        );
    }
}