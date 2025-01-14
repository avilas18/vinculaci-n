package com.ug.ec.controller.apis;

import com.ug.ec.dto.cita_medica.CitaMedicaDto;
import com.ug.ec.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaMedicaController {
    @Autowired
    private CitaMedicaService citaMedicaService;

    @GetMapping("/medicas")
    public ResponseEntity<List<CitaMedicaDto>> getAllCitasMedicas() {
        return new ResponseEntity<>(
                citaMedicaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/medicas/{id}")
    public ResponseEntity<CitaMedicaDto> getByIdCitaMedica(@PathVariable Long id) {
        return new ResponseEntity<>(
                citaMedicaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping("/medicas")
    public ResponseEntity<CitaMedicaDto> createCitaMedica(@RequestBody CitaMedicaDto citaMedicaDto) {
        return new ResponseEntity<>(
                citaMedicaService.create(citaMedicaDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/medicas")
    public ResponseEntity<CitaMedicaDto> updateCitaMedica(@RequestBody CitaMedicaDto citaMedicaDto) {
        return new ResponseEntity<>(
                citaMedicaService.update(citaMedicaDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/medicas/{id}")
    public ResponseEntity<String> deleteCitaMedica(@PathVariable Long id) {
        citaMedicaService.delete(id);

        return new ResponseEntity<>(
                "Registro eliminado",
                HttpStatus.OK
        );
    }
}
