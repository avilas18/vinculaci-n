package com.ug.ec.interfaces;

import com.ug.ec.domain.MedicamentoStock;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockCreateDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockSearchDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockUpdateDto;

import java.util.List;

public interface IMedicamentoStock {
    List<MedicamentoStockDto> getAll();
    MedicamentoStockSearchDto getById(Long id);
    MedicamentoStockDto create(MedicamentoStockCreateDto dto);
    MedicamentoStockDto update(MedicamentoStockUpdateDto dto);
    void fieldsUpdate(MedicamentoStock destino, MedicamentoStockUpdateDto origen);
    void delete(Long id);
}
