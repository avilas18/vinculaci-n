package com.ug.ec.controller.apis;

import com.ug.ec.dto.CatalogoDto;
import com.ug.ec.service.CatalogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalogos")
public class CatalogoController {
    @Autowired
    private CatalogoService catalogoService;

    @GetMapping
    public ResponseEntity<List<CatalogoDto>> getAllCatalogos() {
        List<CatalogoDto> catalogos = catalogoService.getAll();
        return new ResponseEntity<>(catalogos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CatalogoDto> getCatalogoById(@PathVariable Long id) {
        CatalogoDto catalogo = catalogoService.getById(id);
        return new ResponseEntity<>(catalogo, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CatalogoDto> createCatalogo(@RequestBody CatalogoDto catalogoDto) {
        CatalogoDto createdCatalogo = catalogoService.create(catalogoDto);
        return new ResponseEntity<>(createdCatalogo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CatalogoDto> updateCatalogo(
            @PathVariable Long id,
            @RequestBody CatalogoDto catalogoDto
    ) {
        CatalogoDto updatedCatalogo = catalogoService.update(id, catalogoDto);
        return new ResponseEntity<>(updatedCatalogo, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCatalogo(@PathVariable Long id) {
        catalogoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
