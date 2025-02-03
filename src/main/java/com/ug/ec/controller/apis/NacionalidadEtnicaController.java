package com.ug.ec.controller.apis;

import com.ug.ec.dto.NacionalidadEtnicaDto;
import com.ug.ec.service.NacionalidadEtnicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nacionalidades-etnicas")
public class NacionalidadEtnicaController {

    @Autowired
    private NacionalidadEtnicaService nacionalidadEtnicaService;

    @GetMapping
    public ResponseEntity<List<NacionalidadEtnicaDto>> getAllNacionalidadesEtnicas() {
        return new ResponseEntity<List<NacionalidadEtnicaDto>>(
                nacionalidadEtnicaService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<NacionalidadEtnicaDto> getNacionalidadEtnicaById(@PathVariable Long id) {
        return new ResponseEntity<NacionalidadEtnicaDto>(
                nacionalidadEtnicaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<NacionalidadEtnicaDto> createNacionalidadEtnica(@RequestBody NacionalidadEtnicaDto nacionalidadEtnicaDto) {
        return new ResponseEntity<NacionalidadEtnicaDto>(
                nacionalidadEtnicaService.create(nacionalidadEtnicaDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<NacionalidadEtnicaDto> updateNacionalidadEtnica(
            @PathVariable Long id, @RequestBody NacionalidadEtnicaDto nacionalidadEtnicaDto) {

        return new ResponseEntity<NacionalidadEtnicaDto>(
                nacionalidadEtnicaService.update(id, nacionalidadEtnicaDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteNacionalidadEtnica(@PathVariable Long id) {
        nacionalidadEtnicaService.delete(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
}
