package com.ug.ec.controller.apis;

import com.ug.ec.dto.contacto.ContactoCreateDto;
import com.ug.ec.dto.contacto.ContactoDto;
import com.ug.ec.dto.contacto.ContactoSearchDto;
import com.ug.ec.dto.contacto.ContactoUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.ContactoService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactos")
public class ContactoController {
    @Autowired
    private ContactoService contactoService;

    @GetMapping
    public ResponseEntity<List<ContactoDto>> getAllContactos() {
        return new ResponseEntity<>(
                contactoService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactoSearchDto> getByIdContacto(@PathVariable Long id) {
        return new ResponseEntity<>(
                contactoService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<ContactoDto> createContacto(
            @Valid @RequestBody ContactoCreateDto dto,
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
                contactoService.create(dto),
                HttpStatus.CREATED
        );

    }

    @PutMapping
    public ResponseEntity<ContactoDto> updateContacto(
            @Valid @RequestBody ContactoUpdateDto dto,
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
                contactoService.update(dto),
                HttpStatus.OK
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContacto(@PathVariable Long id) {
        contactoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
