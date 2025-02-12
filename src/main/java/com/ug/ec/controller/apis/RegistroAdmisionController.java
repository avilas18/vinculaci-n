package com.ug.ec.controller.apis;

import com.ug.ec.dto.registro_admision.RegistroAdmisionCreateDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionSearchDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.RegistroAdmisionService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registros-admisiones")
public class RegistroAdmisionController {
    @Autowired
    private RegistroAdmisionService registroAdmisionService;

    @GetMapping
    public ResponseEntity<List<RegistroAdmisionDto>> getAllRegistros() {
        List<RegistroAdmisionDto> registros = registroAdmisionService.getAll();
        return new ResponseEntity<>(registros, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistroAdmisionSearchDto> getByIdRegistro(@PathVariable Long id) {
        return new ResponseEntity<>(registroAdmisionService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<RegistroAdmisionDto> createRegistro(
            @Valid @RequestBody RegistroAdmisionCreateDto registroDto,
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

        RegistroAdmisionDto createdRegistro = registroAdmisionService.create(registroDto);
        return new ResponseEntity<>(createdRegistro, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<RegistroAdmisionDto> updateRegistro(
            @Valid @RequestBody RegistroAdmisionUpdateDto dto,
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

        RegistroAdmisionDto updatedRegistro = registroAdmisionService.update(dto);
        return new ResponseEntity<>(updatedRegistro, HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegistro(@PathVariable Long id) {
        registroAdmisionService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
