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
    public ResponseEntity<List<CatalogoDto>> getAll() {
        List<CatalogoDto> catalogos = catalogoService.getAll();
        return new ResponseEntity<>(catalogos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CatalogoDto> getById(@PathVariable Long id) {
        CatalogoDto catalogo = catalogoService.getById(id);
        if (catalogo != null) {
            return new ResponseEntity<>(catalogo, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<CatalogoDto> create(@RequestBody CatalogoDto catalogoDto) {
        CatalogoDto newCatologo = catalogoService.create(catalogoDto);
        return new ResponseEntity<>(newCatologo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CatalogoDto> update(@PathVariable Long id, @RequestBody CatalogoDto catalogoDto) {
        CatalogoDto updatedCatalogo = catalogoService.update(id, catalogoDto);
        if (updatedCatalogo != null) {
            return new ResponseEntity<>(updatedCatalogo, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        catalogoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
