package com.ug.ec.controller.apis;

import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaCreateDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaSearchDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.NacionalidadEtnicaService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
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
    public ResponseEntity<NacionalidadEtnicaSearchDto> getNacionalidadEtnicaById(@PathVariable Long id) {
        return new ResponseEntity<>(
                nacionalidadEtnicaService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<NacionalidadEtnicaDto> createNacionalidadEtnica(
            @Valid @RequestBody NacionalidadEtnicaCreateDto dto,
            BindingResult result
    ) throws CustomException {

        if(result.hasFieldErrors()) {
            throw new CustomException(
                    "Error de campos",
                    ValidationBindingResult.getValidationErrors(result),
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        return new ResponseEntity<>(
                nacionalidadEtnicaService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<NacionalidadEtnicaDto> updateNacionalidadEtnica(
            @RequestBody NacionalidadEtnicaUpdateDto dto,
            BindingResult result
    ) throws CustomException {

        if(result.hasFieldErrors()) {
            throw new CustomException(
                    "Error de campos",
                    ValidationBindingResult.getValidationErrors(result),
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        return new ResponseEntity<>(
                nacionalidadEtnicaService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteNacionalidadEtnica(@PathVariable Long id) {
        nacionalidadEtnicaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
