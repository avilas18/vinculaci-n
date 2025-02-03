package com.ug.ec.controller.apis;

import com.ug.ec.dto.MedicamentoStockDto;
import com.ug.ec.service.MedicamentoStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocks-medicamentos")
public class MedicamentoStockController {

    @Autowired
    private MedicamentoStockService medicamentoStockService;

    @GetMapping
    public ResponseEntity<List<MedicamentoStockDto>> getAllMedicamentosStocks() {
        return new ResponseEntity<List<MedicamentoStockDto>>(
                medicamentoStockService.getAll(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<MedicamentoStockDto> getMedicamentoStockById(@PathVariable Long id) {
        return new ResponseEntity<MedicamentoStockDto>(
                medicamentoStockService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<MedicamentoStockDto> createMedicamentoStock(@RequestBody MedicamentoStockDto medicamentoStockDto) {
        return new ResponseEntity<MedicamentoStockDto>(
                medicamentoStockService.create(medicamentoStockDto),
                HttpStatus.CREATED
        );
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<MedicamentoStockDto> updateMedicamentoStock(
            @PathVariable Long id, @RequestBody MedicamentoStockDto medicamentoStockDto) {

        return new ResponseEntity<MedicamentoStockDto>(
                medicamentoStockService.update(id, medicamentoStockDto),
                HttpStatus.OK
        );
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteMedicamentoStock(@PathVariable Long id) {
        medicamentoStockService.delete(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
}
