package com.ug.ec.controller.apis;

import com.ug.ec.dto.medicamento.MedicamentoCreateDto;
import com.ug.ec.dto.medicamento.MedicamentoDto;
import com.ug.ec.dto.medicamento.MedicamentoSearchDto;
import com.ug.ec.dto.medicamento.MedicamentoUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.MedicamentoService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoController {

    @Autowired
    private MedicamentoService medicamentoService;

    @GetMapping
    public ResponseEntity<List<MedicamentoDto>> getAllMedicamentos() {

        return new ResponseEntity<>(medicamentoService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicamentoSearchDto> getByIdMedicamento(@PathVariable Long id) {

        return new ResponseEntity<>(medicamentoService.getById(id), HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<MedicamentoDto> createMedicamento(
            @Valid @RequestBody MedicamentoCreateDto dto,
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

        return new ResponseEntity<>(medicamentoService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicamentoDto> updateMedicamento(
            @Valid @RequestBody MedicamentoUpdateDto dto,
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

        return new ResponseEntity<>(medicamentoService.update(dto), HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicamento(@PathVariable Long id) {
        medicamentoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
