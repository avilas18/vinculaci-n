package com.ug.ec.controller.apis;

import com.ug.ec.dto.medicamento_stock.MedicamentoStockCreateDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockSearchDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockUpdateDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.MedicamentoStockService;
import com.ug.ec.utils.ValidationBindingResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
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

    @GetMapping("/{id}")
    public ResponseEntity<MedicamentoStockSearchDto> getByIdMedicamentoStock(@PathVariable Long id) {
        return new ResponseEntity<>(
                medicamentoStockService.getById(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<MedicamentoStockDto> createMedicamentoStock(
            @Valid @RequestBody MedicamentoStockCreateDto dto,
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
                medicamentoStockService.create(dto),
                HttpStatus.CREATED
        );
    }

    @PutMapping
    public ResponseEntity<MedicamentoStockDto> updateMedicamentoStock(
            @Valid @RequestBody MedicamentoStockUpdateDto dto,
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

        return new ResponseEntity<MedicamentoStockDto>(
                medicamentoStockService.update(dto),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicamentoStock(@PathVariable Long id) {
        medicamentoStockService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
