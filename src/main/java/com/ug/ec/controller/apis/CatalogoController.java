package com.ug.ec.controller.apis;

import com.ug.ec.dto.CatalogoDto;
import com.ug.ec.service.CatalogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citamedicas")
public class CatalogoController {
    @Autowired
    private CatalogoService catalogoService;

    @GetMapping(value = "/id")
    public ResponseEntity<List<CatalogoDto>> getAllCatalogo() {
        return new ResponseEntity<List<CatalogoDto>>(
                catalogoService.getAll(),
                HttpStatus.OK
        );
    }



}
